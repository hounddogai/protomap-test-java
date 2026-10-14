package com.acme.finance.investor.capitalcall.budget;

public final class CapitalCallQuotas {
    private CapitalCallQuotas() {}

    /** Starts a capital call quota in status draft. */
    public static CapitalCallQuota newCapitalCallQuota(String code, String label) {
        return new CapitalCallQuota(code, label, 0, 0.0, "", "", CapitalCallQuotaStatus.DRAFT);
    }
}
