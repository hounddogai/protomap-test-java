package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceRuleWorkflows {
    private StandalonePriceRuleWorkflows() {}

    public static StandalonePriceRuleWorkflow newStandalonePriceRuleWorkflow(StandalonePriceRuleStore store, Clock clock) {
        return new StandalonePriceRuleWorkflow(
                store,
                StandalonePriceRuleRules.defaultStandalonePriceRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
