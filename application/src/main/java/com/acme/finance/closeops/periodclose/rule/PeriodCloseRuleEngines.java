package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseRuleEngines {
    private PeriodCloseRuleEngines() {}

    public static PeriodCloseRuleEngine defaultPeriodCloseRuleEngine(Registry flags) {
        return new PeriodCloseRuleEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseRuleAdjuster(
                                new ArrayList<>(List.of(1031.0, 1242.0, 2318.0, 3465.0)),
                                new ArrayList<>(List.of(1.0, 0.81, 1.18, 1.08))),
                        new RoundingPeriodCloseRuleAdjuster(5.0),
                        new FlaggedPeriodCloseRuleAdjuster(flags, "period-close-rule-weighted", 5.1),
                        new PercentPeriodCloseRuleAdjuster(-18.6),
                        new PeriodCloseRuleBatchSizeOffsetAdjuster(1.91),
                        new CapPeriodCloseRuleAdjuster(9514.0))),
                new ArrayList<>(),
                4.3,
                77339.4);
    }
}
