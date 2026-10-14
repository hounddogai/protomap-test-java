package com.acme.finance.revrec.billing.budget;

public final class ManualBillingNotices {
    private ManualBillingNotices() {}

    /** Starts a manual billing notice in status proposed. */
    public static ManualBillingNotice newManualBillingNotice(String code, String label) {
        return new ManualBillingNotice(
                code,
                label,
                0.0,
                0,
                0,
                0,
                0.0,
                "",
                0,
                "",
                0,
                ManualBillingNoticeStatus.PROPOSED);
    }
}
