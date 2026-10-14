package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public final class CollateralSlotEngines {
    private CollateralSlotEngines() {}

    public static CollateralSlotEngine defaultCollateralSlotEngine() {
        return new CollateralSlotEngine(
                new ArrayList<>(List.of(
                        new TieredCollateralSlotAdjuster(
                                new ArrayList<>(List.of(2426.0, 2900.0, 7163.0, 8144.0)),
                                new ArrayList<>(List.of(0.98, 0.91, 1.11, 0.91))),
                        new PercentCollateralSlotAdjuster(1.3),
                        new RoundingCollateralSlotAdjuster(0.05))),
                new ArrayList<>(),
                3.8,
                52555.4);
    }
}
