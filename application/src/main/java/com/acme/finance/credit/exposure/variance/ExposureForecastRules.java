package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public final class ExposureForecastRules {
    private ExposureForecastRules() {}

    public static ExposureForecastValidator defaultExposureForecastValidator() {
        return new ExposureForecastValidator(
                new ArrayList<>(List.of(
                        new ExposureForecastCodePrefixRule("OPS"),
                        new ExposureForecastTagsLimitRule(86400, new ArrayList<>(List.of("primary"))),
                        new ExposureForecastBookingDateRangeRule(255, 86400),
                        new ExposureForecastRequiredNameRule("exposure forecast needs this field"),
                        new ExposureForecastAllowedCodeRule(new ArrayList<>()))));
    }
}
