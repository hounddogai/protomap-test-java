package com.acme.finance.credit.collateral.cycle;

public final class CollateralRollups {
    private CollateralRollups() {}

    /** Starts a collateral rollup in status requested. */
    public static CollateralRollup newCollateralRollup(String code, String name) {
        return new CollateralRollup(code, name, 0, "", 0, 0.0, "", 0.0, CollateralRollupStatus.REQUESTED);
    }
}
