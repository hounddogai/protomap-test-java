package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPerformanceObligationClaimRules {
    private FallbackPerformanceObligationClaimRules() {}

    public static FallbackPerformanceObligationClaimValidator defaultFallbackPerformanceObligationClaimValidator() {
        return new FallbackPerformanceObligationClaimValidator(
                new ArrayList<>(List.of(
                        new FallbackPerformanceObligationClaimRequiredTitleRule(
                                "fallback performance obligation claim needs a value"),
                        new FallbackPerformanceObligationClaimAllowedRegionRule(new ArrayList<>(List.of("lenient", "tiered"))),
                        new FallbackPerformanceObligationClaimRequiredCodeRule(
                                "fallback performance obligation claim needs an entry"),
                        new FallbackPerformanceObligationClaimRequiredCountryRule(
                                "fallback performance obligation claim needs an entry"))));
    }
}
