package com.acme.finance.credit.collateral.forecast;

import java.util.HashMap;

public final class CollateralExceptions {
    private CollateralExceptions() {}

    /** Starts a collateral exception in status requested. */
    public static CollateralException newCollateralException(String code, String title) {
        return new CollateralException(
                code,
                title,
                "",
                0,
                0,
                false,
                0.0,
                new HashMap<>(),
                "",
                0.0,
                CollateralExceptionStatus.REQUESTED);
    }
}
