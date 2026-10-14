package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRemeasurementTemplateRules {
    private FallbackRemeasurementTemplateRules() {}

    public static FallbackRemeasurementTemplateValidator defaultFallbackRemeasurementTemplateValidator() {
        return new FallbackRemeasurementTemplateValidator(
                new ArrayList<>(List.of(
                        new FallbackRemeasurementTemplateRequiredLabelRule("fallback remeasurement template needs a value"),
                        new FallbackRemeasurementTemplateRequiredDescriptionRule(
                                "fallback remeasurement template needs a value"),
                        new FallbackRemeasurementTemplateAllowedCodeRule(new ArrayList<>()))));
    }
}
