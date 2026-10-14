package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationEntryRules {
    private PerformanceObligationEntryRules() {}

    public static PerformanceObligationEntryValidator defaultPerformanceObligationEntryValidator() {
        return new PerformanceObligationEntryValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationEntryAllowedNameRule(new ArrayList<>()),
                        new PerformanceObligationEntryRequiredEntityCodeRule("performance obligation entry needs a value"),
                        new PerformanceObligationEntryRequiredCodeRule("performance obligation entry needs this field"),
                        new PerformanceObligationEntryCodeLengthRule(120),
                        new PerformanceObligationEntryRequiredNameRule("performance obligation entry needs an entry"),
                        new PerformanceObligationEntryNameLengthRule(86400))));
    }
}
