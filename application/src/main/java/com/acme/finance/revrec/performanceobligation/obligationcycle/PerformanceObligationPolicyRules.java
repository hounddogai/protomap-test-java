package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationPolicyRules {
    private PerformanceObligationPolicyRules() {}

    public static PerformanceObligationPolicyValidator defaultPerformanceObligationPolicyValidator() {
        return new PerformanceObligationPolicyValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationPolicyChecksumLengthRule(16),
                        new PerformanceObligationPolicyRequiredCodeRule("performance obligation policy needs a value"),
                        new PerformanceObligationPolicyCodePrefixRule("ACM"),
                        new PerformanceObligationPolicyRequiredNameRule("performance obligation policy needs this field"))));
    }
}
