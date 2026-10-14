package com.acme.finance.fpna.variance.template;

public final class RegionalVarianceAgreements {
    private RegionalVarianceAgreements() {}

    /** Starts a regional variance agreement in status draft. */
    public static RegionalVarianceAgreement newRegionalVarianceAgreement(String code, String title) {
        return new RegionalVarianceAgreement(
                code,
                title,
                "",
                0,
                "",
                0,
                "",
                "",
                0,
                0.0,
                RegionalVarianceAgreementStatus.DRAFT);
    }
}
