package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationWindowRules {
    private PerformanceObligationWindowRules() {}

    public static PerformanceObligationWindowValidator defaultPerformanceObligationWindowValidator() {
        return new PerformanceObligationWindowValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationWindowNameLengthRule(64),
                        new PerformanceObligationWindowExpiresAtRangeRule(64, 1000),
                        new PerformanceObligationWindowCodePrefixRule("Q"),
                        new PerformanceObligationWindowAllowedCostCenterRule(new ArrayList<>()),
                        new PerformanceObligationWindowRequiredNotesRule("performance obligation window needs an entry"))));
    }
}
