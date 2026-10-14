package com.acme.finance.credit.collateral.agreement;

public final class RegionalCollateralAgreements {
    private RegionalCollateralAgreements() {}

    /** Starts a regional collateral agreement in status requested. */
    public static RegionalCollateralAgreement newRegionalCollateralAgreement(String code, String name) {
        return new RegionalCollateralAgreement(
                code,
                name,
                0.0,
                0,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                RegionalCollateralAgreementStatus.REQUESTED);
    }
}
