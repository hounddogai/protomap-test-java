package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationTemplateRules {
    private PerformanceObligationTemplateRules() {}

    public static PerformanceObligationTemplateValidator defaultPerformanceObligationTemplateValidator() {
        return new PerformanceObligationTemplateValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationTemplatePhoneLengthRule(255),
                        new PerformanceObligationTemplateRequiredLabelRule("performance obligation template needs this field"),
                        new PerformanceObligationTemplateRequiredCodeRule("performance obligation template needs this field"),
                        new PerformanceObligationTemplateEntityCodeLengthRule(64),
                        new PerformanceObligationTemplateCodePrefixRule("ACM"))));
    }
}
