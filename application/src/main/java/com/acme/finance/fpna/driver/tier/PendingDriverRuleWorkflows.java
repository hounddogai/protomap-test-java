package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingDriverRuleWorkflows {
    private PendingDriverRuleWorkflows() {}

    public static PendingDriverRuleService newPendingDriverRuleService(PendingDriverRuleStore store, Clock clock, Registry flags) {
        return new PendingDriverRuleService(
                store,
                PendingDriverRuleRules.defaultPendingDriverRuleValidator(),
                clock,
                new ArrayList<>(),
                PendingDriverRuleEngines.defaultPendingDriverRuleEngine(flags));
    }
}
