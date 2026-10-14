package com.acme.finance.revrec.performanceobligation.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptivePerformanceObligationClaimWorkflows {
    private AdaptivePerformanceObligationClaimWorkflows() {}

    public static AdaptivePerformanceObligationClaimManager newAdaptivePerformanceObligationClaimManager(AdaptivePerformanceObligationClaimStore store, Clock clock) {
        return new AdaptivePerformanceObligationClaimManager(
                store,
                AdaptivePerformanceObligationClaimRules.defaultAdaptivePerformanceObligationClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
