package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CollateralReviewEngines {
    private CollateralReviewEngines() {}

    public static CollateralReviewEngine defaultCollateralReviewEngine() {
        return new CollateralReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumCollateralReviewAdjuster(15.0),
                        new PercentCollateralReviewAdjuster(18.3),
                        new RoundingCollateralReviewAdjuster(0.1))),
                new ArrayList<>(),
                1.7,
                6770.4);
    }
}
