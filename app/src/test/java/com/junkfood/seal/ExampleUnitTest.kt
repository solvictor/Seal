package com.junkfood.seal

import com.junkfood.seal.util.connectWithDelimiter
import com.junkfood.seal.util.Format
import com.junkfood.seal.util.VideoInfo
import com.junkfood.seal.util.directVideoUrl
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testTextJoin() {
        assertEquals(
            connectWithDelimiter("123", "456", "789", delimiter = ","),
            listOf(123, 456, 789).joinToString(separator = ",") { it.toString() },
        )
        assertEquals(connectWithDelimiter(delimiter = ","), "")
        assertEquals(emptyList<String>().joinToString(separator = ",") { it }, "")
    }

    @Test
    fun directVideoUrlPrefersTopLevelUrl() {
        val info =
            VideoInfo(
                url = "https://cdn.example/video.mp4",
                formats = listOf(Format(url = "https://cdn.example/other.mp4", vcodec = "h264")),
            )

        assertEquals("https://cdn.example/video.mp4", info.directVideoUrl())
    }

    @Test
    fun directVideoUrlFallsBackToBestMp4VideoFormat() {
        val info =
            VideoInfo(
                formats =
                    listOf(
                        Format(
                            url = "https://cdn.example/video.webm",
                            ext = "webm",
                            vcodec = "vp9",
                            height = 2160.0,
                        ),
                        Format(
                            url = "https://cdn.example/video.mp4",
                            ext = "mp4",
                            vcodec = "h264",
                            height = 1080.0,
                        ),
                        Format(
                            url = "https://cdn.example/audio.m4a",
                            ext = "m4a",
                            vcodec = "none",
                            height = 0.0,
                        ),
                    )
            )

        assertEquals("https://cdn.example/video.mp4", info.directVideoUrl())
    }

    @Test
    fun directVideoUrlIsUnavailableWithoutVideoFormatUrls() {
        val info =
            VideoInfo(
                formats =
                    listOf(
                        Format(url = "https://cdn.example/audio.m4a", ext = "m4a", vcodec = "none")
                    )
            )

        assertEquals(null, info.directVideoUrl())
    }
}
