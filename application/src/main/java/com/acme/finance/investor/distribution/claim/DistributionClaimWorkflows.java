package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DistributionClaimWorkflows {
    private DistributionClaimWorkflows() {}

    public static DistributionClaimWorkflow newDistributionClaimWorkflow(DistributionClaimStore store, Clock clock) {
        return new DistributionClaimWorkflow(
                store,
                DistributionClaimRules.defaultDistributionClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
