package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePerformanceObligationPolicyRules {
    private AdaptivePerformanceObligationPolicyRules() {}

    public static AdaptivePerformanceObligationPolicyValidator defaultAdaptivePerformanceObligationPolicyValidator() {
        return new AdaptivePerformanceObligationPolicyValidator(
                new ArrayList<>(List.of(
                        new AdaptivePerformanceObligationPolicyRequiredLabelRule(
                                "adaptive performance obligation policy needs this field"),
                        new AdaptivePerformanceObligationPolicyRequiredCodeRule(
                                "adaptive performance obligation policy needs an entry"),
                        new AdaptivePerformanceObligationPolicyRegionLengthRule(86400),
                        new AdaptivePerformanceObligationPolicyAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new AdaptivePerformanceObligationPolicyLabelLengthRule(1000))));
    }
}
