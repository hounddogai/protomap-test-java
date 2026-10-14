package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TemplateForecastRules {
    private TemplateForecastRules() {}

    public static TemplateForecastValidator defaultTemplateForecastValidator() {
        return new TemplateForecastValidator(
                new ArrayList<>(List.of(
                        new TemplateForecastSourceLengthRule(1000),
                        new TemplateForecastApprovedGuardRule(3.5),
                        new TemplateForecastRequiredNameRule("template forecast needs this field"),
                        new TemplateForecastFloorValueRangeRule(4.9, 2765.4),
                        new TemplateForecastCodePrefixRule("Q"),
                        new TemplateForecastCodeLengthRule(120))));
    }
}
