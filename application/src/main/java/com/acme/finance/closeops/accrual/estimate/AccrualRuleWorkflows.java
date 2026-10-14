package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualRuleWorkflows {
    private AccrualRuleWorkflows() {}

    public static AccrualRuleService newAccrualRuleService(AccrualRuleStore store, Clock clock) {
        return new AccrualRuleService(
                store,
                AccrualRuleRules.defaultAccrualRuleValidator(),
                clock,
                new ArrayList<>(),
                AccrualRuleEngines.defaultAccrualRuleEngine());
    }
}
