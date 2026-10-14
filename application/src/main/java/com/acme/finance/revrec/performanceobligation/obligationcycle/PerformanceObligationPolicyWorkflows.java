package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PerformanceObligationPolicyWorkflows {
    private PerformanceObligationPolicyWorkflows() {}

    public static PerformanceObligationPolicyCoordinator newPerformanceObligationPolicyCoordinator(PerformanceObligationPolicyStore store, Clock clock) {
        return new PerformanceObligationPolicyCoordinator(
                store,
                PerformanceObligationPolicyRules.defaultPerformanceObligationPolicyValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationPolicyEngines.defaultPerformanceObligationPolicyEngine());
    }
}
