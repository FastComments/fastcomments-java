

# APIQuestionConfig


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**tenantId** | **String** |  |  |
|**name** | **String** |  |  |
|**question** | **String** |  |  |
|**helpText** | **String** |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  [optional] |
|**createdBy** | **String** |  |  [optional] |
|**usedCount** | **Double** |  |  [optional] |
|**lastUsed** | **OffsetDateTime** |  |  [optional] |
|**type** | **String** | One of nps, slider, star, thumbs, choice, multi, emoji, scale. Answers: nps 0-10, slider min-max, star 1-numStars, thumbs 1 (up) or 0 (down), choice &#x3D; option index, multi &#x3D; option indexes (values), emoji/scale &#x3D; option index + 1. |  |
|**numStars** | **Double** |  |  [optional] |
|**min** | **Double** |  |  [optional] |
|**max** | **Double** |  |  [optional] |
|**defaultValue** | **Double** |  |  [optional] |
|**labelNegative** | **String** |  |  [optional] |
|**labelPositive** | **String** |  |  [optional] |
|**customOptions** | [**List&lt;APIQuestionConfigOption&gt;**](APIQuestionConfigOption.md) | Option labels for choice, multi, emoji and scale questions. |  [optional] |
|**subQuestionIds** | **List&lt;String&gt;** |  |  [optional] |
|**alwaysShowSubQuestions** | **Boolean** |  |  [optional] |
|**subQuestionConditions** | [**List&lt;SubQuestionCondition&gt;**](SubQuestionCondition.md) | Sub-questions listed here only show when this question&#39;s answer matches. Others always show. |  [optional] |
|**commentBoxCondition** | [**QuestionCondition**](QuestionCondition.md) | When set, the comment box only shows when this question&#39;s answer matches. |  [optional] |
|**commentBoxPrompt** | **String** | Placeholder for the comment box when commentBoxCondition reveals it. |  [optional] |
|**reportingOrder** | **Double** |  |  [optional] |



