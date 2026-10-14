package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedSpendLimitRuleEngines {
    private WeightedSpendLimitRuleEngines() {}

    public static WeightedSpendLimitRuleEngine defaultWeightedSpendLimitRuleEngine() {
        return new WeightedSpendLimitRuleEngine(
                new ArrayList<>(List.of(
                        new CapWeightedSpendLimitRuleAdjuster(11779.0),
                        new CountryWeightedSpendLimitRuleAdjuster(
                                new HashMap<>(Map.of("central", 1.24, "west", 1.24, "online", 0.77))),
                        new RoundingWeightedSpendLimitRuleAdjuster(0.1),
                        new TieredWeightedSpendLimitRuleAdjuster(
                                new ArrayList<>(List.of(181.0, 5366.0, 9912.0)),
                                new ArrayList<>(List.of(1.15, 1.19, 0.94))),
                        new WeightedSpendLimitRulePriorityOffsetAdjuster(0.19),
                        new MinimumWeightedSpendLimitRuleAdjuster(45.5))),
                new ArrayList<>(),
                3.7,
                77675.5);
    }
}
