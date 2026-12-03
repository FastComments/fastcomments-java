package com.fastcomments;

import com.fastcomments.api.DefaultApi;
import com.fastcomments.invoker.ApiClient;
import com.fastcomments.invoker.ApiException;
import com.fastcomments.model.APISSOUser;
import com.fastcomments.model.APITenantPackage;
import com.fastcomments.model.APITenantUser;
import com.fastcomments.model.APIUserBadgeProgress;
import com.fastcomments.model.APIUserNotification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Real records often lack optional fields, so these check that they parse. Requires FASTCOMMENTS_API_KEY and
 * FASTCOMMENTS_TENANT_ID; skipped when they are not set.
 */
public class ListResponsesTest {

    private static final String API_KEY = System.getenv("FASTCOMMENTS_API_KEY");
    private static final String TENANT_ID = System.getenv("FASTCOMMENTS_TENANT_ID");
    private static final String BASE_URL =
            System.getenv().getOrDefault("FASTCOMMENTS_BASE_URL", "https://fastcomments.com");

    private DefaultApi api;

    @BeforeEach
    public void setUp() {
        assumeTrue(API_KEY != null && !API_KEY.isEmpty(), "FASTCOMMENTS_API_KEY is required");
        assumeTrue(TENANT_ID != null && !TENANT_ID.isEmpty(), "FASTCOMMENTS_TENANT_ID is required");
        ApiClient apiClient = new ApiClient();
        apiClient.setBasePath(BASE_URL);
        apiClient.setApiKey(API_KEY);
        api = new DefaultApi(apiClient);
    }

    @Test
    public void ssoUsersParse() throws ApiException {
        List<APISSOUser> users = api.getSSOUsers(TENANT_ID).execute().getUsers();
        assertFalse(users.isEmpty());
        for (APISSOUser user : users) {
            assertNotNull(user.getId());
        }
    }

    @Test
    public void badgeProgressParses() throws ApiException {
        List<APIUserBadgeProgress> progresses =
                api.getUserBadgeProgressList(TENANT_ID).execute().getUserBadgeProgresses();
        assertFalse(progresses.isEmpty());
        for (APIUserBadgeProgress progress : progresses) {
            assertNotNull(progress.getId());
        }
    }

    @Test
    public void tenantUsersPackagesAndNotificationsParse() throws ApiException {
        for (APITenantUser user : api.getTenantUsers(TENANT_ID).execute().getTenantUsers()) {
            assertNotNull(user.getId());
        }
        for (APITenantPackage tenantPackage : api.getTenantPackages(TENANT_ID).execute().getTenantPackages()) {
            assertNotNull(tenantPackage.getId());
        }
        for (APIUserNotification notification : api.getNotifications(TENANT_ID).execute().getNotifications()) {
            assertNotNull(notification.getId());
        }
    }
}
