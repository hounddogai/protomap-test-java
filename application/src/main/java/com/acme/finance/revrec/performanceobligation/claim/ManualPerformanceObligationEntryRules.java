package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public final class ManualPerformanceObligationEntryRules {
    private ManualPerformanceObligationEntryRules() {}

    public static ManualPerformanceObligationEntryValidator defaultManualPerformanceObligationEntryValidator() {
        return new ManualPerformanceObligationEntryValidator(
                new ArrayList<>(List.of(
                        new ManualPerformanceObligationEntryRequiredLabelRule(
                                "manual performance obligation entry needs this field"),
                        new ManualPerformanceObligationEntryUnitLengthRule(86400),
                        new ManualPerformanceObligationEntryRequiredUnitRule(
                                "manual performance obligation entry needs this field"),
                        new ManualPerformanceObligationEntryCodePrefixRule("ACM"))));
    }
}
