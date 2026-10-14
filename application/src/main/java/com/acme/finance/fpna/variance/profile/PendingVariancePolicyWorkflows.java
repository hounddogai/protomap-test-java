package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingVariancePolicyWorkflows {
    private PendingVariancePolicyWorkflows() {}

    public static PendingVariancePolicyManager newPendingVariancePolicyManager(PendingVariancePolicyStore store, Clock clock) {
        return new PendingVariancePolicyManager(
                store,
                PendingVariancePolicyRules.defaultPendingVariancePolicyValidator(),
                clock,
                new ArrayList<>(),
                PendingVariancePolicyEngines.defaultPendingVariancePolicyEngine());
    }
}
