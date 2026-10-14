package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultAllocationPolicyWorkflows {
    private DefaultAllocationPolicyWorkflows() {}

    public static DefaultAllocationPolicyManager newDefaultAllocationPolicyManager(DefaultAllocationPolicyStore store, Clock clock) {
        return new DefaultAllocationPolicyManager(
                store,
                DefaultAllocationPolicyRules.defaultDefaultAllocationPolicyValidator(),
                clock,
                new ArrayList<>(),
                DefaultAllocationPolicyEngines.defaultDefaultAllocationPolicyEngine());
    }
}
