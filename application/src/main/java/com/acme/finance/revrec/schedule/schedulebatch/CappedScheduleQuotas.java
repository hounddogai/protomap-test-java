package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.HashMap;

public final class CappedScheduleQuotas {
    private CappedScheduleQuotas() {}

    /** Starts a capped schedule quota in status proposed. */
    public static CappedScheduleQuota newCappedScheduleQuota(String code, String title) {
        return new CappedScheduleQuota(
                code,
                title,
                0.0,
                new HashMap<>(),
                0,
                0.0,
                0,
                CappedScheduleQuotaStatus.PROPOSED);
    }
}
