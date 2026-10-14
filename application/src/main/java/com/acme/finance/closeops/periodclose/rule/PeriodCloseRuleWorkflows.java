package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodCloseRuleWorkflows {
    private PeriodCloseRuleWorkflows() {}

    public static PeriodCloseRuleService newPeriodCloseRuleService(PeriodCloseRuleStore store, Clock clock, Registry flags) {
        return new PeriodCloseRuleService(
                store,
                PeriodCloseRuleRules.defaultPeriodCloseRuleValidator(),
                clock,
                new ArrayList<>(),
                PeriodCloseRuleEngines.defaultPeriodCloseRuleEngine(flags));
    }
}
