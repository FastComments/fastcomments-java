

# APIPendingWebhookEventComment

The stored comment, which still uses _id. Internal fields may be present too.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  [optional] |
|**tenantId** | **String** |  |  [optional] |
|**urlId** | **String** |  |  [optional] |
|**url** | **String** |  |  [optional] |
|**pageTitle** | **String** |  |  [optional] |
|**userId** | **String** |  |  [optional] |
|**anonUserId** | **String** |  |  [optional] |
|**commenterEmail** | **String** |  |  [optional] |
|**commenterName** | **String** |  |  [optional] |
|**commenterLink** | **String** |  |  [optional] |
|**comment** | **String** |  |  [optional] |
|**commentHTML** | **String** |  |  [optional] |
|**parentId** | **String** |  |  [optional] |
|**date** | **OffsetDateTime** |  |  [optional] |
|**expireAt** | **OffsetDateTime** |  |  [optional] |
|**votes** | **Integer** |  |  [optional] |
|**votesUp** | **Integer** |  |  [optional] |
|**votesDown** | **Integer** |  |  [optional] |
|**flagCount** | **Integer** |  |  [optional] |
|**rating** | **Double** |  |  [optional] |
|**verified** | **Boolean** |  |  [optional] |
|**reviewed** | **Boolean** |  |  [optional] |
|**approved** | **Boolean** |  |  [optional] |
|**imported** | **Boolean** |  |  [optional] |
|**isSpam** | **Boolean** |  |  [optional] |
|**isDeleted** | **Boolean** |  |  [optional] |
|**isDeletedUser** | **Boolean** |  |  [optional] |
|**isByAdmin** | **Boolean** |  |  [optional] |
|**isByModerator** | **Boolean** |  |  [optional] |
|**isPinned** | **Boolean** |  |  [optional] |
|**isLocked** | **Boolean** |  |  [optional] |
|**hasImages** | **Boolean** |  |  [optional] |
|**hasLinks** | **Boolean** |  |  [optional] |
|**hasCode** | **Boolean** |  |  [optional] |
|**locale** | **String** |  |  [optional] |
|**externalId** | **String** |  |  [optional] |
|**externalParentId** | **String** |  |  [optional] |
|**avatarSrc** | **String** |  |  [optional] |
|**displayLabel** | **String** |  |  [optional] |
|**domain** | **String** |  |  [optional] |
|**mentions** | [**List&lt;CommentUserMentionInfo&gt;**](CommentUserMentionInfo.md) |  |  [optional] |
|**hashTags** | [**List&lt;CommentUserHashTagInfo&gt;**](CommentUserHashTagInfo.md) |  |  [optional] |
|**badges** | [**List&lt;CommentUserBadgeInfo&gt;**](CommentUserBadgeInfo.md) |  |  [optional] |
|**moderationGroupIds** | **List&lt;String&gt;** |  |  [optional] |
|**feedbackIds** | **List&lt;String&gt;** |  |  [optional] |
|**poll** | **Object** |  |  [optional] |
|**meta** | **Map&lt;String, Object&gt;** | Construct a type with a set of properties K of type T |  [optional] |



