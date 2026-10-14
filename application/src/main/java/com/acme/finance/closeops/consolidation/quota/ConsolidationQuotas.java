package com.acme.finance.closeops.consolidation.quota;

public final class ConsolidationQuotas {
    private ConsolidationQuotas() {}

    /** Starts a consolidation quota in status proposed. */
    public static ConsolidationQuota newConsolidationQuota(String code, String label) {
        return new ConsolidationQuota(code, label, "", "", "", 0, ConsolidationQuotaStatus.PROPOSED);
    }
}
