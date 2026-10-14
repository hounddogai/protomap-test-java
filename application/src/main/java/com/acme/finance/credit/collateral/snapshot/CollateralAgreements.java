package com.acme.finance.credit.collateral.snapshot;

public final class CollateralAgreements {
    private CollateralAgreements() {}

    /** Starts a collateral agreement in status created. */
    public static CollateralAgreement newCollateralAgreement(String code, String name) {
        return new CollateralAgreement(
                code,
                name,
                0,
                0,
                0.0,
                0.0,
                "",
                "",
                "",
                0.0,
                false,
                CollateralAgreementStatus.CREATED);
    }
}
