package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalRuleWorkflows {
    private RenewalRuleWorkflows() {}

    public static RenewalRuleManager newRenewalRuleManager(RenewalRuleStore store, Clock clock) {
        return new RenewalRuleManager(store, RenewalRuleRules.defaultRenewalRuleValidator(), clock, new ArrayList<>());
    }
}
