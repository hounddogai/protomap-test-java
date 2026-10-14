package com.acme.finance.regreport.filing.filingsummary;

public final class StrictFilingNotices {
    private StrictFilingNotices() {}

    /** Starts a strict filing notice in status proposed. */
    public static StrictFilingNotice newStrictFilingNotice(String code, String title) {
        return new StrictFilingNotice(code, title, 0, 0.0, 0, "", "", "", StrictFilingNoticeStatus.PROPOSED);
    }
}
