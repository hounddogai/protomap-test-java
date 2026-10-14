package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAuditRules {
    private PerformanceObligationAuditRules() {}

    public static PerformanceObligationAuditValidator defaultPerformanceObligationAuditValidator() {
        return new PerformanceObligationAuditValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationAuditCodePrefixRule("REF"),
                        new PerformanceObligationAuditRequiredNameRule("performance obligation audit needs this field"),
                        new PerformanceObligationAuditRequiredCodeRule("performance obligation audit needs an entry"),
                        new PerformanceObligationAuditRequiredTitleRule("performance obligation audit needs this field"),
                        new PerformanceObligationAuditCodeLengthRule(64))));
    }
}
