package com.acme.finance.revrec.billing.metric;

public final class StrictBillingNotices {
    private StrictBillingNotices() {}

    /** Starts a strict billing notice in status proposed. */
    public static StrictBillingNotice newStrictBillingNotice(String code, String label) {
        return new StrictBillingNotice(code, label, "", 0, 0.0, StrictBillingNoticeStatus.PROPOSED);
    }
}
