package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationRuleWorkflows {
    private ConsolidationRuleWorkflows() {}

    public static ConsolidationRuleCoordinator newConsolidationRuleCoordinator(ConsolidationRuleStore store, Clock clock) {
        return new ConsolidationRuleCoordinator(
                store,
                ConsolidationRuleRules.defaultConsolidationRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
