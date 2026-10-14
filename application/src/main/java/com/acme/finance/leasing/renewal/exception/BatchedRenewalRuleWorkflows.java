package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedRenewalRuleWorkflows {
    private BatchedRenewalRuleWorkflows() {}

    public static BatchedRenewalRuleCoordinator newBatchedRenewalRuleCoordinator(BatchedRenewalRuleStore store, Clock clock, Registry flags) {
        return new BatchedRenewalRuleCoordinator(
                store,
                BatchedRenewalRuleRules.defaultBatchedRenewalRuleValidator(),
                clock,
                new ArrayList<>(),
                BatchedRenewalRuleEngines.defaultBatchedRenewalRuleEngine(flags));
    }
}
