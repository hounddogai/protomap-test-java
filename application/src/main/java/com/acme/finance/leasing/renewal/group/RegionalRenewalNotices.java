package com.acme.finance.leasing.renewal.group;

public final class RegionalRenewalNotices {
    private RegionalRenewalNotices() {}

    /** Starts a regional renewal notice in status new. */
    public static RegionalRenewalNotice newRegionalRenewalNotice(String code, String title) {
        return new RegionalRenewalNotice(code, title, "", "", false, 0, 0.0, 0, "", RegionalRenewalNoticeStatus.NEW);
    }
}
