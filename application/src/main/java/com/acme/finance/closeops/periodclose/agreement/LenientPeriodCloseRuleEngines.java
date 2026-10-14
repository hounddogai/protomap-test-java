package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientPeriodCloseRuleEngines {
    private LenientPeriodCloseRuleEngines() {}

    public static LenientPeriodCloseRuleEngine defaultLenientPeriodCloseRuleEngine(Registry flags) {
        return new LenientPeriodCloseRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientPeriodCloseRuleAdjuster(flags, "lenient-period-close-rule-weighted", 5.2),
                        new PercentLenientPeriodCloseRuleAdjuster(17.9),
                        new RoundingLenientPeriodCloseRuleAdjuster(5.0),
                        new CapLenientPeriodCloseRuleAdjuster(41248.0),
                        new LenientPeriodCloseRuleCostOffsetAdjuster(1.59),
                        new TieredLenientPeriodCloseRuleAdjuster(
                                new ArrayList<>(List.of(1680.0, 2839.0, 7703.0, 8677.0)),
                                new ArrayList<>(List.of(1.06, 1.13, 1.06, 0.94))))),
                new ArrayList<>(),
                4.1,
                91075.5);
    }
}
