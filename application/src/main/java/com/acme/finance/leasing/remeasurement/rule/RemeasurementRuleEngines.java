package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementRuleEngines {
    private RemeasurementRuleEngines() {}

    public static RemeasurementRuleEngine defaultRemeasurementRuleEngine(Registry flags) {
        return new RemeasurementRuleEngine(
                new ArrayList<>(List.of(
                        new CapRemeasurementRuleAdjuster(23304.0),
                        new PercentRemeasurementRuleAdjuster(-23.0),
                        new FlaggedRemeasurementRuleAdjuster(flags, "remeasurement-rule-adaptive", -6.4),
                        new TieredRemeasurementRuleAdjuster(
                                new ArrayList<>(List.of(4684.0, 5935.0)),
                                new ArrayList<>(List.of(0.9, 1.1))))),
                new ArrayList<>(),
                0.8,
                36805.0);
    }
}
