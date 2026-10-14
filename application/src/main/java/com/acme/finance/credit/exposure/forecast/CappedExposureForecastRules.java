package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CappedExposureForecastRules {
    private CappedExposureForecastRules() {}

    public static CappedExposureForecastValidator defaultCappedExposureForecastValidator() {
        return new CappedExposureForecastValidator(
                new ArrayList<>(List.of(
                        new CappedExposureForecastCodePrefixRule("Q"),
                        new CappedExposureForecastRequiredCodeRule("capped exposure forecast needs this field"),
                        new CappedExposureForecastCodeLengthRule(3600),
                        new CappedExposureForecastRequiredLabelRule("capped exposure forecast needs an entry"),
                        new CappedExposureForecastAllowedCategoryRule(new ArrayList<>(List.of("scheduled"))))));
    }
}
