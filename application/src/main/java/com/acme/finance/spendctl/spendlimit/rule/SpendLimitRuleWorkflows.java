package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitRuleWorkflows {
    private SpendLimitRuleWorkflows() {}

    public static SpendLimitRuleDesk newSpendLimitRuleDesk(SpendLimitRuleStore store, Clock clock, Registry flags) {
        return new SpendLimitRuleDesk(
                store,
                SpendLimitRuleRules.defaultSpendLimitRuleValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitRuleEngines.defaultSpendLimitRuleEngine(flags));
    }
}
