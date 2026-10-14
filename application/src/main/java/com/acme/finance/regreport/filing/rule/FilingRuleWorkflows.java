package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingRuleWorkflows {
    private FilingRuleWorkflows() {}

    public static FilingRuleManager newFilingRuleManager(FilingRuleStore store, Clock clock) {
        return new FilingRuleManager(
                store,
                FilingRuleRules.defaultFilingRuleValidator(),
                clock,
                new ArrayList<>(),
                FilingRuleEngines.defaultFilingRuleEngine());
    }
}
