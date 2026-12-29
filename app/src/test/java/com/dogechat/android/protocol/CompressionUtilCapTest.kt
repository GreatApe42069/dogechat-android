package com.dogechat.android.protocol

import org.junit.Assert.assertNull
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.util.zip.Deflater

class CompressionUtilCapTest {
    @Test
    fun `compression utility rejects invalid expansion sizes directly`() {
        val max = com.dogechat.android.util.AppConstants.Protocol.MAX_PAYLOAD_LENGTH

        assertNull(CompressionUtil.decompress(ByteArray(0), 1))
        assertNull(CompressionUtil.decompress(rawDeflate(ByteArray(0)), 0))
        assertNull(CompressionUtil.decompress(byteArrayOf(0x03), -1))
        assertNull(CompressionUtil.decompress(byteArrayOf(0x03), max + 1))
    }

    private fun rawDeflate(data: ByteArray): ByteArray {
        val deflater = Deflater(Deflater.DEFAULT_COMPRESSION, true)
        return try {
            deflater.setInput(data)
            deflater.finish()
            val output = ByteArrayOutputStream()
            val buffer = ByteArray(1_024)
            while (!deflater.finished()) {
                val count = deflater.deflate(buffer)
                output.write(buffer, 0, count)
            }
            output.toByteArray()
        } finally {
            deflater.end()
        }
    }
}
