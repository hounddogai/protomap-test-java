package com.acme.finance.regreport.filing.score;

public final class FilingNotices {
    private FilingNotices() {}

    /** Starts a filing notice in status proposed. */
    public static FilingNotice newFilingNotice(String code, String name) {
        return new FilingNotice(code, name, "", 0, "", 0, "", "", 0.0, 0.0, FilingNoticeStatus.PROPOSED);
    }
}
