package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationOverrideRules {
    private PerformanceObligationOverrideRules() {}

    public static PerformanceObligationOverrideValidator defaultPerformanceObligationOverrideValidator() {
        return new PerformanceObligationOverrideValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationOverrideRequiredNameRule("performance obligation override needs an entry"),
                        new PerformanceObligationOverrideMarginRangeRule(3.8, 689.0),
                        new PerformanceObligationOverrideCodePrefixRule("REF"),
                        new PerformanceObligationOverrideNameLengthRule(64),
                        new PerformanceObligationOverrideFiscalPeriodLengthRule(16))));
    }
}
