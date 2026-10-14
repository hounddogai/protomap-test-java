package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedLeaseRuleWorkflows {
    private WeightedLeaseRuleWorkflows() {}

    public static WeightedLeaseRuleManager newWeightedLeaseRuleManager(WeightedLeaseRuleStore store, Clock clock) {
        return new WeightedLeaseRuleManager(
                store,
                WeightedLeaseRuleRules.defaultWeightedLeaseRuleValidator(),
                clock,
                new ArrayList<>());
    }
}
