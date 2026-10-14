package com.acme.finance.regreport.template.templatenotice;

public final class PrimaryTemplateNotices {
    private PrimaryTemplateNotices() {}

    /** Starts a primary template notice in status created. */
    public static PrimaryTemplateNotice newPrimaryTemplateNotice(String code, String label) {
        return new PrimaryTemplateNotice(code, label, "", "", 0, false, PrimaryTemplateNoticeStatus.CREATED);
    }
}
