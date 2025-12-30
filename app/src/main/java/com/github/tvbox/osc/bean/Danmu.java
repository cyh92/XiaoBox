package com.github.tvbox.osc.bean;

import android.text.TextUtils;
import android.util.Xml;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 弹幕数据解析类 - 使用 XmlPullParser 替代 simple-xml 以修复 CVE-2017-1000190
 */
public class Danmu {

    private List<Data> data;

    public static Danmu fromXml(String str) {
        try {
            Danmu danmu = new Danmu();
            List<Data> dataList = new ArrayList<>();

            XmlPullParser parser = Xml.newPullParser();
            parser.setFeature(XmlPullParser.FEATURE_PROCESS_NAMESPACES, false);
            parser.setInput(new StringReader(str));

            int eventType = parser.getEventType();
            while (eventType != XmlPullParser.END_DOCUMENT) {
                if (eventType == XmlPullParser.START_TAG) {
                    String tagName = parser.getName();
                    if ("d".equals(tagName)) {
                        Data dataItem = new Data();
                        dataItem.param = parser.getAttributeValue(null, "p");
                        dataItem.text = parser.nextText();
                        dataList.add(dataItem);
                    }
                }
                eventType = parser.next();
            }

            danmu.data = dataList;
            return danmu;
        } catch (Exception e) {
            e.printStackTrace();
            return new Danmu();
        }
    }

    public List<Data> getData() {
        return data == null ? Collections.emptyList() : data;
    }

    /**
     * 弹幕数据项
     */
    public static class Data {

        public String param;

        public String text;

        public String getParam() {
            return TextUtils.isEmpty(param) ? "" : param;
        }

        public String getText() {
            return TextUtils.isEmpty(text) ? "" : text;
        }
    }
}
