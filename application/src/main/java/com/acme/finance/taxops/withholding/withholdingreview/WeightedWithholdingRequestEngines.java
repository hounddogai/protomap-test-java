package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;

public final class WeightedWithholdingRequestEngines {
    private WeightedWithholdingRequestEngines() {}

    public static WeightedWithholdingRequestEngine defaultWeightedWithholdingRequestEngine() {
        return new WeightedWithholdingRequestEngine(
                new ArrayList<>(List.of(
                        new CapWeightedWithholdingRequestAdjuster(41827.0),
                        new PercentWeightedWithholdingRequestAdjuster(2.7),
                        new MinimumWeightedWithholdingRequestAdjuster(27.3),
                        new TieredWeightedWithholdingRequestAdjuster(
                                new ArrayList<>(List.of(854.0, 2035.0, 3490.0, 9264.0)),
                                new ArrayList<>(List.of(1.11, 1.04, 0.94, 0.8))))),
                new ArrayList<>(),
                3.1,
                87141.3);
    }
}
