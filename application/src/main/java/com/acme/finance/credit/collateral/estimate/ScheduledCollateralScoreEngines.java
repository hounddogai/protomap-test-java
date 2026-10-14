package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCollateralScoreEngines {
    private ScheduledCollateralScoreEngines() {}

    public static ScheduledCollateralScoreEngine defaultScheduledCollateralScoreEngine() {
        return new ScheduledCollateralScoreEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledCollateralScoreAdjuster(0.1),
                        new MinimumScheduledCollateralScoreAdjuster(44.3),
                        new PercentScheduledCollateralScoreAdjuster(-11.3),
                        new ScheduledCollateralScoreWeightOffsetAdjuster(0.16))),
                new ArrayList<>(),
                1.2,
                64814.2);
    }
}
