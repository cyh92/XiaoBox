package com.github.tvbox.osc.util;

/**
 * 安全工具类 - 用于防止路径遍历等安全漏洞
 */
public class SecurityUtil {

    /**
     * 检查路径是否包含路径遍历攻击模式
     * @param path 要检查的路径
     * @return 如果路径安全返回 true，否则返回 false
     */
    public static boolean isSafePath(String path) {
        if (path == null || path.isEmpty()) {
            return false;
        }

        // 检查路径遍历模式
        if (path.contains("../") || path.contains("..\\")) {
            return false;
        }

        // 检查绝对路径（通常不允许在 Web 请求中使用）
        if (path.startsWith("/") && path.length() > 1 && path.contains(":")) {
            return false;
        }

        return true;
    }

    /**
     * 规范化路径，移除路径遍历组件
     * @param path 原始路径
     * @return 规范化后的安全路径
     */
    public static String normalizePath(String path) {
        if (path == null || path.isEmpty()) {
            return "";
        }

        // 替换所有路径遍历模式
        String normalized = path.replace("..", "")
                .replace("\\.", "")
                .replace("/", "_")
                .replace("\\", "_");

        return normalized;
    }

    /**
     * 验证 URL 参数是否安全
     * @param url URL 字符串
     * @return 如果 URL 安全返回 true，否则返回 false
     */
    public static boolean isSafeUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }

        // 检查协议白名单
        String lowerUrl = url.toLowerCase();
        if (!lowerUrl.startsWith("http://") && 
            !lowerUrl.startsWith("https://") && 
            !lowerUrl.startsWith("ftp://") &&
            !lowerUrl.startsWith("sftp://")) {
            return false;
        }

        // 防止 JavaScript 注入
        if (lowerUrl.contains("javascript:")) {
            return false;
        }

        return true;
    }

    /**
     * 限制字符串长度
     * @param input 输入字符串
     * @param maxLength 最大长度
     * @return 被截断的安全字符串
     */
    public static String truncate(String input, int maxLength) {
        if (input == null) {
            return "";
        }
        if (input.length() <= maxLength) {
            return input;
        }
        return input.substring(0, maxLength);
    }
}
