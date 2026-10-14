package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class ForecastAgreementRules {
    private ForecastAgreementRules() {}

    public static ForecastAgreementValidator defaultForecastAgreementValidator() {
        return new ForecastAgreementValidator(
                new ArrayList<>(List.of(
                        new ForecastAgreementTagsLimitRule(120, new ArrayList<>()),
                        new ForecastAgreementCodePrefixRule("X"),
                        new ForecastAgreementCodeLengthRule(32),
                        new ForecastAgreementMinimumRangeRule(9.0, 4273.0),
                        new ForecastAgreementStartsAtRangeRule(16, 3600))));
    }
}
