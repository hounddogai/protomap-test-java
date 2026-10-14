package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DriverRuleWorkflows {
    private DriverRuleWorkflows() {}

    public static DriverRuleService newDriverRuleService(DriverRuleStore store, Clock clock) {
        return new DriverRuleService(store, DriverRuleRules.defaultDriverRuleValidator(), clock, new ArrayList<>());
    }
}
