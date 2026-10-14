package com.acme.finance.taxops.filing.allocation;

public final class FilingNotices {
    private FilingNotices() {}

    /** Starts a filing notice in status idle. */
    public static FilingNotice newFilingNotice(String code, String label) {
        return new FilingNotice(code, label, 0, "", "", 0, "", "", FilingNoticeStatus.IDLE);
    }
}
