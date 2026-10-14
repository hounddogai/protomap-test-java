package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveCovenantBaselineWorkflows {
    private AdaptiveCovenantBaselineWorkflows() {}

    public static AdaptiveCovenantBaselineCoordinator newAdaptiveCovenantBaselineCoordinator(AdaptiveCovenantBaselineStore store, Clock clock) {
        return new AdaptiveCovenantBaselineCoordinator(
                store,
                AdaptiveCovenantBaselineRules.defaultAdaptiveCovenantBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
