package com.acme.finance.regreport.statutoryreturn.variance;

public final class LenientStatutoryReturnAgreements {
    private LenientStatutoryReturnAgreements() {}

    /** Starts a lenient statutory return agreement in status proposed. */
    public static LenientStatutoryReturnAgreement newLenientStatutoryReturnAgreement(String code, String name) {
        return new LenientStatutoryReturnAgreement(
                code,
                name,
                0,
                "",
                0.0,
                false,
                LenientStatutoryReturnAgreementStatus.PROPOSED);
    }
}
