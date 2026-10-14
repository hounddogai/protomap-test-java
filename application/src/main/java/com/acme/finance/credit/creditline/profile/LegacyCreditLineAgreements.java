package com.acme.finance.credit.creditline.profile;

public final class LegacyCreditLineAgreements {
    private LegacyCreditLineAgreements() {}

    /** Starts a legacy credit line agreement in status requested. */
    public static LegacyCreditLineAgreement newLegacyCreditLineAgreement(String code, String title) {
        return new LegacyCreditLineAgreement(
                code,
                title,
                0.0,
                "",
                "",
                false,
                0.0,
                "",
                0,
                LegacyCreditLineAgreementStatus.REQUESTED);
    }
}
