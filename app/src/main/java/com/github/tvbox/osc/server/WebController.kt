package com.github.tvbox.osc.server

import com.github.tvbox.osc.event.RefreshEvent
import com.github.tvbox.osc.util.SecurityUtil
import com.yanzhenjie.andserver.annotation.GetMapping
import com.yanzhenjie.andserver.annotation.QueryParam
import com.yanzhenjie.andserver.annotation.ResponseBody
import com.yanzhenjie.andserver.annotation.RestController
import org.greenrobot.eventbus.EventBus

@RestController
class WebController {

    @GetMapping(path = ["/index.html", "/api/remote/version"])
    @ResponseBody
    fun hello(): String {
        return "hello"
    }

    @GetMapping("/api/updateUrl")
    @ResponseBody
    fun play(@QueryParam("url") url: String): String {
        return try {
            // CVE-2024-41310 修复：验证 URL 安全性
            if (!SecurityUtil.isSafeUrl(url)) {
                return "error: Invalid URL"
            }
            
            // 限制 URL 长度（防止缓冲区溢出攻击）
            val safeUrl = SecurityUtil.truncate(url, 2048)
            
            EventBus.getDefault().post(RefreshEvent(RefreshEvent.TYPE_PUSH_URL, safeUrl))
            "ok"
        } catch (e: Exception) {
            e.printStackTrace()
            "error:" + e.message
        }
    }

}