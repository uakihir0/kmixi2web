package work.socialhub.kmixi2web.api.request

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber
import kotlinx.serialization.protobuf.ProtoPacked
import work.socialhub.kmixi2web.entity.PostMaskType
import work.socialhub.kmixi2web.entity.PostPublishingType
import kotlin.js.JsExport

@Serializable
@JsExport
class GetPostRequest(
    @ProtoNumber(1)
    var postId: String,
)

@Serializable
@JsExport
class GetPostsRequest(
    @ProtoNumber(1)
    var postIds: List<String> = emptyList(),
)

@Serializable
@JsExport
class GetRepliesRequest(
    @ProtoNumber(1)
    var postId: String,
    @ProtoNumber(2)
    var limit: Int? = null,
    @ProtoNumber(3)
    var cursor: String? = null,
)

@Serializable
@JsExport
class GetReplyAncestorsRequest(
    @ProtoNumber(1)
    var postId: String,
    @ProtoNumber(2)
    var limit: Int? = null,
)

@Serializable
@JsExport
class GetThreadPostsRequest(
    @ProtoNumber(1)
    var threadPostId: String,
    @ProtoNumber(2)
    var untilCursorId: String? = null,
    @ProtoNumber(3)
    var sinceCursorId: String? = null,
    @ProtoNumber(4)
    var limit: Int? = null,
    @ProtoNumber(5)
    var endCursorId: String? = null,
)

@Serializable
@JsExport
class CreatePostRequest(
    @ProtoNumber(1)
    var text: String,
    @ProtoNumber(2)
    var inReplyToPostId: String? = null,
    @ProtoNumber(3)
    var quotePostId: String? = null,
    @ProtoNumber(4)
    var mediaIds: List<String> = emptyList(),
    @ProtoNumber(5)
    var repostId: String? = null,
    @ProtoNumber(6)
    var isSensitive: Boolean = false,
    @ProtoNumber(7)
    var communityId: String? = null,
    @ProtoNumber(8)
    var attachedCommunityId: String? = null,
    @ProtoNumber(9)
    @ProtoPacked
    var decorations: List<Int> = emptyList(),
    @ProtoNumber(10)
    var maskType: PostMaskType? = null,
    @ProtoNumber(11)
    var maskCaption: String? = null,
    @ProtoNumber(12)
    var publishingType: PostPublishingType? = null,
    /** Poll to attach to the new post. The web client does not combine it with media. */
    @ProtoNumber(18)
    var poll: CreatePollParams? = null,
)

/**
 * Poll settings for [CreatePostRequest.poll] (field 18).
 *
 * The web client offers 2 to 4 options of up to 25 characters each, and a
 * duration of 3 hours, 24 hours (default), 3 days, or 7 days.
 */
@Serializable
@JsExport
class CreatePollParams(
    @ProtoNumber(1)
    var options: List<String> = emptyList(),
    /** Seconds until the poll closes. */
    @ProtoNumber(2)
    var durationSeconds: Int? = null,
)

@Serializable
@JsExport
class DeletePostRequest(
    @ProtoNumber(1)
    var postId: String,
)

@Serializable
@JsExport
class CreateBookmarkRequest(
    @ProtoNumber(1)
    var postId: String,
)

@Serializable
@JsExport
class DeleteBookmarkRequest(
    @ProtoNumber(1)
    var postId: String,
)

@Serializable
@JsExport
class DeleteRepostRequest(
    @ProtoNumber(1)
    var referencePostId: String,
)

@Serializable
@JsExport
class GetQuotePostsRequest(
    @ProtoNumber(1)
    var postId: String,
    @ProtoNumber(2)
    var limit: Int? = null,
    @ProtoNumber(3)
    var cursor: String? = null,
)

@Serializable
@JsExport
class VotePollRequest(
    @ProtoNumber(1)
    var postId: String,
    /** [work.socialhub.kmixi2web.entity.PollOption.index] of the chosen option. */
    @ProtoNumber(2)
    var optionIndex: Int,
)
