package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredSpendLimitRuleWorkflows {
    private TieredSpendLimitRuleWorkflows() {}

    public static TieredSpendLimitRuleService newTieredSpendLimitRuleService(TieredSpendLimitRuleStore store, Clock clock) {
        return new TieredSpendLimitRuleService(
                store,
                TieredSpendLimitRuleRules.defaultTieredSpendLimitRuleValidator(),
                clock,
                new ArrayList<>(),
                TieredSpendLimitRuleEngines.defaultTieredSpendLimitRuleEngine());
    }
}
