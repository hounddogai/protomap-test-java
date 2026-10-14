package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedSpendLimitRuleWorkflows {
    private WeightedSpendLimitRuleWorkflows() {}

    public static WeightedSpendLimitRuleService newWeightedSpendLimitRuleService(WeightedSpendLimitRuleStore store, Clock clock) {
        return new WeightedSpendLimitRuleService(
                store,
                WeightedSpendLimitRuleRules.defaultWeightedSpendLimitRuleValidator(),
                clock,
                new ArrayList<>(),
                WeightedSpendLimitRuleEngines.defaultWeightedSpendLimitRuleEngine());
    }
}
