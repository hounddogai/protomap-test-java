package com.acme.finance.revrec.performanceobligation.milestone;

public final class LenientPerformanceObligationAgreements {
    private LenientPerformanceObligationAgreements() {}

    /** Starts a lenient performance obligation agreement in status planned. */
    public static LenientPerformanceObligationAgreement newLenientPerformanceObligationAgreement(String code, String label) {
        return new LenientPerformanceObligationAgreement(
                code,
                label,
                0,
                0,
                false,
                LenientPerformanceObligationAgreementStatus.PLANNED);
    }
}
