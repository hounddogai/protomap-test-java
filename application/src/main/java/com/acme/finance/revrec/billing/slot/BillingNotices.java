package com.acme.finance.revrec.billing.slot;

import java.util.HashMap;

public final class BillingNotices {
    private BillingNotices() {}

    /** Starts a billing notice in status planned. */
    public static BillingNotice newBillingNotice(String code, String title) {
        return new BillingNotice(
                code,
                title,
                new HashMap<>(),
                "",
                0,
                "",
                "",
                false,
                0,
                0.0,
                BillingNoticeStatus.PLANNED);
    }
}
