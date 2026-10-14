package com.acme.finance.taxops.filing.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFilingVarianceEngines {
    private RollingFilingVarianceEngines() {}

    public static RollingFilingVarianceEngine defaultRollingFilingVarianceEngine() {
        return new RollingFilingVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingFilingVarianceAdjuster(0.1),
                        new RollingFilingVarianceBudgetOffsetAdjuster(0.62),
                        new CapRollingFilingVarianceAdjuster(1079.0),
                        new LabelRollingFilingVarianceAdjuster(new HashMap<>(Map.of("retail", 1.12, "east", 0.9))),
                        new TieredRollingFilingVarianceAdjuster(
                                new ArrayList<>(List.of(2969.0, 8660.0)),
                                new ArrayList<>(List.of(0.89, 0.81))))),
                new ArrayList<>(),
                0.5,
                83847.7);
    }
}
