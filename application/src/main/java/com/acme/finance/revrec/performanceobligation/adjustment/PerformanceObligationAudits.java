package com.acme.finance.revrec.performanceobligation.adjustment;

public final class PerformanceObligationAudits {
    private PerformanceObligationAudits() {}

    /** Starts a performance obligation audit in status proposed. */
    public static PerformanceObligationAudit newPerformanceObligationAudit(String code, String name) {
        return new PerformanceObligationAudit(
                code,
                name,
                0,
                "",
                "",
                0.0,
                0,
                0,
                0.0,
                "",
                "",
                PerformanceObligationAuditStatus.PROPOSED);
    }
}
