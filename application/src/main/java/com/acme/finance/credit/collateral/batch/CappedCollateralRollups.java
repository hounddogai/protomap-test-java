package com.acme.finance.credit.collateral.batch;

public final class CappedCollateralRollups {
    private CappedCollateralRollups() {}

    /** Starts a capped collateral rollup in status draft. */
    public static CappedCollateralRollup newCappedCollateralRollup(String code, String label) {
        return new CappedCollateralRollup(
                code,
                label,
                false,
                "",
                "",
                "",
                "",
                0,
                false,
                0.0,
                CappedCollateralRollupStatus.DRAFT);
    }
}
