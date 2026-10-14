package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalWithholdingRuleWorkflows {
    private RegionalWithholdingRuleWorkflows() {}

    public static RegionalWithholdingRuleCoordinator newRegionalWithholdingRuleCoordinator(RegionalWithholdingRuleStore store, Clock clock) {
        return new RegionalWithholdingRuleCoordinator(
                store,
                RegionalWithholdingRuleRules.defaultRegionalWithholdingRuleValidator(),
                clock,
                new ArrayList<>(),
                RegionalWithholdingRuleEngines.defaultRegionalWithholdingRuleEngine());
    }
}
