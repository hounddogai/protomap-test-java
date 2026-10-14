package com.acme.finance.credit.collateral.collateralestimate;

import java.util.HashMap;

public final class CollateralTiers {
    private CollateralTiers() {}

    /** Starts a collateral tier in status planned. */
    public static CollateralTier newCollateralTier(String code, String label) {
        return new CollateralTier(
                code,
                label,
                0,
                0,
                "",
                0.0,
                new HashMap<>(),
                "",
                "",
                "",
                "",
                CollateralTierStatus.PLANNED);
    }
}
