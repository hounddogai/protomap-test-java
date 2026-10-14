package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCollateralPlanEngines {
    private FallbackCollateralPlanEngines() {}

    public static FallbackCollateralPlanEngine defaultFallbackCollateralPlanEngine() {
        return new FallbackCollateralPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackCollateralPlanAdjuster(17.2),
                        new CapFallbackCollateralPlanAdjuster(44405.0),
                        new FallbackCollateralPlanVersionOffsetAdjuster(1.9))),
                new ArrayList<>(),
                1.6,
                49411.7);
    }
}
