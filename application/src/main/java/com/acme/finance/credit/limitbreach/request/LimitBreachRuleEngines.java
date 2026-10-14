package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachRuleEngines {
    private LimitBreachRuleEngines() {}

    public static LimitBreachRuleEngine defaultLimitBreachRuleEngine(Registry flags) {
        return new LimitBreachRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumLimitBreachRuleAdjuster(13.2),
                        new FlaggedLimitBreachRuleAdjuster(flags, "limit-breach-rule-batched", 4.5),
                        new TieredLimitBreachRuleAdjuster(
                                new ArrayList<>(List.of(46.0, 4601.0, 6122.0)),
                                new ArrayList<>(List.of(1.05, 0.87, 0.96))),
                        new PercentLimitBreachRuleAdjuster(-8.3))),
                new ArrayList<>(),
                4.3,
                94964.7);
    }
}
