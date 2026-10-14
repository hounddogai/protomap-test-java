package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalCashPositionRuleWorkflows {
    private SeasonalCashPositionRuleWorkflows() {}

    public static SeasonalCashPositionRuleWorkflow newSeasonalCashPositionRuleWorkflow(SeasonalCashPositionRuleStore store, Clock clock, Registry flags) {
        return new SeasonalCashPositionRuleWorkflow(
                store,
                SeasonalCashPositionRuleRules.defaultSeasonalCashPositionRuleValidator(),
                clock,
                new ArrayList<>(),
                SeasonalCashPositionRuleEngines.defaultSeasonalCashPositionRuleEngine(flags));
    }
}
