package com.acme.finance.regreport.template.notice;

public final class TemplateNotices {
    private TemplateNotices() {}

    /** Starts a template notice in status idle. */
    public static TemplateNotice newTemplateNotice(String code, String title) {
        return new TemplateNotice(code, title, 0, 0, 0.0, "", false, false, "", 0.0, TemplateNoticeStatus.IDLE);
    }
}
