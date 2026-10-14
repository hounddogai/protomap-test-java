package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationTargetRules {
    private PerformanceObligationTargetRules() {}

    public static PerformanceObligationTargetValidator defaultPerformanceObligationTargetValidator() {
        return new PerformanceObligationTargetValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationTargetRequiredCodeRule("performance obligation target needs a value"),
                        new PerformanceObligationTargetRequiredInvoiceRefRule("performance obligation target needs a value"),
                        new PerformanceObligationTargetAllowedCodeRule(new ArrayList<>(List.of("default", "manual"))),
                        new PerformanceObligationTargetNameLengthRule(86400),
                        new PerformanceObligationTargetInvoiceRefLengthRule(3600))));
    }
}
