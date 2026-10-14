package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public final class VarianceForecastRules {
    private VarianceForecastRules() {}

    public static VarianceForecastValidator defaultVarianceForecastValidator() {
        return new VarianceForecastValidator(
                new ArrayList<>(List.of(
                        new VarianceForecastRequiredEntityCodeRule("variance forecast needs this field"),
                        new VarianceForecastAllowedLabelRule(new ArrayList<>(List.of("global"))),
                        new VarianceForecastCodePrefixRule("OPS"),
                        new VarianceForecastEntityCodeLengthRule(80))));
    }
}
