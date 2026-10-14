package com.acme.finance.revrec.performanceobligation.preference;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationPreferenceRules {
    private PerformanceObligationPreferenceRules() {}

    public static PerformanceObligationPreferenceValidator defaultPerformanceObligationPreferenceValidator() {
        return new PerformanceObligationPreferenceValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationPreferenceCodeLengthRule(1000),
                        new PerformanceObligationPreferenceRequiredCategoryRule(
                                "performance obligation preference needs a value"),
                        new PerformanceObligationPreferenceUpdatedAtRangeRule(3600, 3600),
                        new PerformanceObligationPreferenceRequiredCodeRule(
                                "performance obligation preference needs this field"))));
    }
}
