package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachOverrideEngines {
    private LimitBreachOverrideEngines() {}

    public static LimitBreachOverrideEngine defaultLimitBreachOverrideEngine() {
        return new LimitBreachOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingLimitBreachOverrideAdjuster(0.1),
                        new TieredLimitBreachOverrideAdjuster(
                                new ArrayList<>(List.of(58.0, 3390.0, 5284.0, 7415.0)),
                                new ArrayList<>(List.of(0.93, 1.15, 1.12, 0.83))),
                        new MinimumLimitBreachOverrideAdjuster(5.5))),
                new ArrayList<>(),
                2.1,
                14409.7);
    }
}
