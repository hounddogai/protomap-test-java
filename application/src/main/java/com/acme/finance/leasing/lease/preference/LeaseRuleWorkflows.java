package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseRuleWorkflows {
    private LeaseRuleWorkflows() {}

    public static LeaseRuleWorkflow newLeaseRuleWorkflow(LeaseRuleStore store, Clock clock) {
        return new LeaseRuleWorkflow(store, LeaseRuleRules.defaultLeaseRuleValidator(), clock, new ArrayList<>());
    }
}
