package com.acme.finance.revrec.billing.notice;

import java.util.HashMap;

public final class RegionalBillingNotices {
    private RegionalBillingNotices() {}

    /** Starts a regional billing notice in status draft. */
    public static RegionalBillingNotice newRegionalBillingNotice(String code, String name) {
        return new RegionalBillingNotice(
                code,
                name,
                0.0,
                "",
                "",
                new HashMap<>(),
                0,
                0.0,
                0,
                RegionalBillingNoticeStatus.DRAFT);
    }
}
