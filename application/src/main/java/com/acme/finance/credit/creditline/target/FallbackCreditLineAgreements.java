package com.acme.finance.credit.creditline.target;

public final class FallbackCreditLineAgreements {
    private FallbackCreditLineAgreements() {}

    /** Starts a fallback credit line agreement in status open. */
    public static FallbackCreditLineAgreement newFallbackCreditLineAgreement(String code, String title) {
        return new FallbackCreditLineAgreement(code, title, "", "", 0.0, 0, FallbackCreditLineAgreementStatus.OPEN);
    }
}
