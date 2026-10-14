package com.acme.finance.fpna.headcountplan.planbundle;

public final class LegacyHeadcountPlanQuotas {
    private LegacyHeadcountPlanQuotas() {}

    /** Starts a legacy headcount plan quota in status new. */
    public static LegacyHeadcountPlanQuota newLegacyHeadcountPlanQuota(String code, String name) {
        return new LegacyHeadcountPlanQuota(
                code,
                name,
                0.0,
                0.0,
                0.0,
                "",
                0,
                false,
                0.0,
                0,
                "",
                LegacyHeadcountPlanQuotaStatus.NEW);
    }
}
