package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredNavRuleWorkflows {
    private TieredNavRuleWorkflows() {}

    public static TieredNavRuleManager newTieredNavRuleManager(TieredNavRuleStore store, Clock clock) {
        return new TieredNavRuleManager(
                store,
                TieredNavRuleRules.defaultTieredNavRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
