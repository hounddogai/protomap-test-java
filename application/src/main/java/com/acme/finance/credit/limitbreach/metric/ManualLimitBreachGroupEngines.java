package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualLimitBreachGroupEngines {
    private ManualLimitBreachGroupEngines() {}

    public static ManualLimitBreachGroupEngine defaultManualLimitBreachGroupEngine(Registry flags) {
        return new ManualLimitBreachGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualLimitBreachGroupAdjuster(flags, "manual-limit-breach-group-global", 2.7),
                        new CapManualLimitBreachGroupAdjuster(25292.0),
                        new TieredManualLimitBreachGroupAdjuster(
                                new ArrayList<>(List.of(2274.0, 5265.0, 5556.0, 6964.0)),
                                new ArrayList<>(List.of(1.0, 1.2, 0.95, 1.17))),
                        new PercentManualLimitBreachGroupAdjuster(-13.9),
                        new MinimumManualLimitBreachGroupAdjuster(7.5),
                        new TitleManualLimitBreachGroupAdjuster(new HashMap<>(Map.of("east", 0.93))))),
                new ArrayList<>(),
                4.4,
                31239.7);
    }
}
