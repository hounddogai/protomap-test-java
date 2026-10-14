package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAdjustmentEngines {
    private LimitBreachAdjustmentEngines() {}

    public static LimitBreachAdjustmentEngine defaultLimitBreachAdjustmentEngine() {
        return new LimitBreachAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingLimitBreachAdjustmentAdjuster(0.1),
                        new MinimumLimitBreachAdjustmentAdjuster(5.9),
                        new LimitBreachAdjustmentScoreOffsetAdjuster(1.7),
                        new CapLimitBreachAdjustmentAdjuster(11856.0),
                        new TieredLimitBreachAdjustmentAdjuster(
                                new ArrayList<>(List.of(3872.0, 8389.0, 9496.0)),
                                new ArrayList<>(List.of(0.85, 0.81, 1.16))))),
                new ArrayList<>(),
                2.0,
                65352.6);
    }
}
