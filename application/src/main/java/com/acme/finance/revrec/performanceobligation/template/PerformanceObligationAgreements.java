package com.acme.finance.revrec.performanceobligation.template;

public final class PerformanceObligationAgreements {
    private PerformanceObligationAgreements() {}

    /** Starts a performance obligation agreement in status requested. */
    public static PerformanceObligationAgreement newPerformanceObligationAgreement(String code, String label) {
        return new PerformanceObligationAgreement(
                code,
                label,
                "",
                "",
                "",
                "",
                0,
                PerformanceObligationAgreementStatus.REQUESTED);
    }
}
