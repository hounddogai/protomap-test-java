package com.acme.finance.fpna.headcountplan.claim;

public final class HeadcountPlanQuotas {
    private HeadcountPlanQuotas() {}

    /** Starts a headcount plan quota in status new. */
    public static HeadcountPlanQuota newHeadcountPlanQuota(String code, String title) {
        return new HeadcountPlanQuota(code, title, "", 0.0, 0, 0.0, false, "", 0.0, HeadcountPlanQuotaStatus.NEW);
    }
}
