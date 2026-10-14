package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalEliminationRuleWorkflows {
    private SeasonalEliminationRuleWorkflows() {}

    public static SeasonalEliminationRuleManager newSeasonalEliminationRuleManager(SeasonalEliminationRuleStore store, Clock clock) {
        return new SeasonalEliminationRuleManager(
                store,
                SeasonalEliminationRuleRules.defaultSeasonalEliminationRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
