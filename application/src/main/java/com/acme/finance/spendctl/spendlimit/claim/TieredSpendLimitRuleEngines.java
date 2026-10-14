package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public final class TieredSpendLimitRuleEngines {
    private TieredSpendLimitRuleEngines() {}

    public static TieredSpendLimitRuleEngine defaultTieredSpendLimitRuleEngine() {
        return new TieredSpendLimitRuleEngine(
                new ArrayList<>(List.of(
                        new PercentTieredSpendLimitRuleAdjuster(-8.7),
                        new CapTieredSpendLimitRuleAdjuster(6243.0),
                        new TieredTieredSpendLimitRuleAdjuster(
                                new ArrayList<>(List.of(3223.0, 7897.0)),
                                new ArrayList<>(List.of(1.2, 0.87))),
                        new MinimumTieredSpendLimitRuleAdjuster(2.0),
                        new RoundingTieredSpendLimitRuleAdjuster(0.05))),
                new ArrayList<>(),
                3.1,
                56106.5);
    }
}
