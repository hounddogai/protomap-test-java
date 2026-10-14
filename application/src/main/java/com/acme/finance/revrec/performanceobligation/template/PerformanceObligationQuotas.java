package com.acme.finance.revrec.performanceobligation.template;

public final class PerformanceObligationQuotas {
    private PerformanceObligationQuotas() {}

    /** Starts a performance obligation quota in status open. */
    public static PerformanceObligationQuota newPerformanceObligationQuota(String code, String name) {
        return new PerformanceObligationQuota(code, name, "", "", 0.0, 0, "", 0, PerformanceObligationQuotaStatus.OPEN);
    }
}
