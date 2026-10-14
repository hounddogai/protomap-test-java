package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public final class ForecastTemplateRules {
    private ForecastTemplateRules() {}

    public static ForecastTemplateValidator defaultForecastTemplateValidator() {
        return new ForecastTemplateValidator(
                new ArrayList<>(List.of(
                        new ForecastTemplateAllowedExternalRefRule(new ArrayList<>(List.of("fallback", "tiered", "strict"))),
                        new ForecastTemplateSequenceRangeRule(16, 255),
                        new ForecastTemplateCodeLengthRule(16),
                        new ForecastTemplateRequiredNameRule("forecast template needs a value"),
                        new ForecastTemplateRequiredExternalRefRule("forecast template needs a value"))));
    }
}
