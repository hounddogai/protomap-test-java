package com.acme.finance.closeops.elimination.quota;

public final class EliminationQuotas {
    private EliminationQuotas() {}

    /** Starts a elimination quota in status new. */
    public static EliminationQuota newEliminationQuota(String code, String name) {
        return new EliminationQuota(code, name, "", false, "", 0.0, 0.0, false, 0, EliminationQuotaStatus.NEW);
    }
}
