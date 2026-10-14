package com.acme.finance.revrec.performanceobligation.mapping;

public final class GlobalPerformanceObligationAgreements {
    private GlobalPerformanceObligationAgreements() {}

    /** Starts a global performance obligation agreement in status idle. */
    public static GlobalPerformanceObligationAgreement newGlobalPerformanceObligationAgreement(String code, String label) {
        return new GlobalPerformanceObligationAgreement(
                code,
                label,
                0,
                "",
                false,
                "",
                "",
                "",
                0,
                "",
                GlobalPerformanceObligationAgreementStatus.IDLE);
    }
}
