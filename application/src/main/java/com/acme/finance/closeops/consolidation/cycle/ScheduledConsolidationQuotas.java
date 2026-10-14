package com.acme.finance.closeops.consolidation.cycle;

public final class ScheduledConsolidationQuotas {
    private ScheduledConsolidationQuotas() {}

    /** Starts a scheduled consolidation quota in status proposed. */
    public static ScheduledConsolidationQuota newScheduledConsolidationQuota(String code, String label) {
        return new ScheduledConsolidationQuota(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                ScheduledConsolidationQuotaStatus.PROPOSED);
    }
}
