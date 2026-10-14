package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;

public final class CollateralOverrides {
    private CollateralOverrides() {}

    /** Starts a collateral override in status open. */
    public static CollateralOverride newCollateralOverride(String code, String label) {
        return new CollateralOverride(
                code,
                label,
                "",
                0.0,
                0,
                0,
                "",
                0,
                new ArrayList<>(),
                0.0,
                "",
                CollateralOverrideStatus.OPEN);
    }
}
