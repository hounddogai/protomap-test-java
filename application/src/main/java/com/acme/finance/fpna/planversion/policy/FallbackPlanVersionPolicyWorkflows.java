package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPlanVersionPolicyWorkflows {
    private FallbackPlanVersionPolicyWorkflows() {}

    public static FallbackPlanVersionPolicyCoordinator newFallbackPlanVersionPolicyCoordinator(FallbackPlanVersionPolicyStore store, Clock clock) {
        return new FallbackPlanVersionPolicyCoordinator(
                store,
                FallbackPlanVersionPolicyRules.defaultFallbackPlanVersionPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
