package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RenewalEstimateWorkflows {
    private RenewalEstimateWorkflows() {}

    public static RenewalEstimateWorkflow newRenewalEstimateWorkflow(RenewalEstimateStore store, Clock clock) {
        return new RenewalEstimateWorkflow(
                store,
                RenewalEstimateRules.defaultRenewalEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
