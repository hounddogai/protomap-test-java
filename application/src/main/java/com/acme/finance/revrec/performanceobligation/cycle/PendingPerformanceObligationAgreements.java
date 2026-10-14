package com.acme.finance.revrec.performanceobligation.cycle;

public final class PendingPerformanceObligationAgreements {
    private PendingPerformanceObligationAgreements() {}

    /** Starts a pending performance obligation agreement in status new. */
    public static PendingPerformanceObligationAgreement newPendingPerformanceObligationAgreement(String code, String label) {
        return new PendingPerformanceObligationAgreement(
                code,
                label,
                0.0,
                0.0,
                "",
                "",
                0.0,
                "",
                false,
                0,
                PendingPerformanceObligationAgreementStatus.NEW);
    }
}
