package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePerformanceObligationClaimRules {
    private AdaptivePerformanceObligationClaimRules() {}

    public static AdaptivePerformanceObligationClaimValidator defaultAdaptivePerformanceObligationClaimValidator() {
        return new AdaptivePerformanceObligationClaimValidator(
                new ArrayList<>(List.of(
                        new AdaptivePerformanceObligationClaimLabelLengthRule(255),
                        new AdaptivePerformanceObligationClaimRateRangeRule(1.8, 4730.9),
                        new AdaptivePerformanceObligationClaimCodePrefixRule("Q"),
                        new AdaptivePerformanceObligationClaimAllowedLabelRule(new ArrayList<>(List.of("pending", "regional"))))));
    }
}
