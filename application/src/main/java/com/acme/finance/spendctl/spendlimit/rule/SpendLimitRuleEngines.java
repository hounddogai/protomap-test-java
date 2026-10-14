package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitRuleEngines {
    private SpendLimitRuleEngines() {}

    public static SpendLimitRuleEngine defaultSpendLimitRuleEngine(Registry flags) {
        return new SpendLimitRuleEngine(
                new ArrayList<>(List.of(
                        new CapSpendLimitRuleAdjuster(45678.0),
                        new PercentSpendLimitRuleAdjuster(15.6),
                        new FlaggedSpendLimitRuleAdjuster(flags, "spend-limit-rule-legacy", -8.7),
                        new LocaleSpendLimitRuleAdjuster(new HashMap<>(Map.of("retail", 0.77, "central", 0.73, "online", 0.97))),
                        new MinimumSpendLimitRuleAdjuster(36.0),
                        new RoundingSpendLimitRuleAdjuster(5.0))),
                new ArrayList<>(),
                2.7,
                51472.1);
    }
}
