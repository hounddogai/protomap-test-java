package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackPerformanceObligationClaimWorkflows {
    private FallbackPerformanceObligationClaimWorkflows() {}

    public static FallbackPerformanceObligationClaimService newFallbackPerformanceObligationClaimService(FallbackPerformanceObligationClaimStore store, Clock clock) {
        return new FallbackPerformanceObligationClaimService(
                store,
                FallbackPerformanceObligationClaimRules.defaultFallbackPerformanceObligationClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
