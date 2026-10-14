package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryForecastAgreementRules {
    private PrimaryForecastAgreementRules() {}

    public static PrimaryForecastAgreementValidator defaultPrimaryForecastAgreementValidator() {
        return new PrimaryForecastAgreementValidator(
                new ArrayList<>(List.of(
                        new PrimaryForecastAgreementRequiredNameRule("primary forecast agreement needs this field"),
                        new PrimaryForecastAgreementCodePrefixRule("Q"),
                        new PrimaryForecastAgreementAllowedNameRule(new ArrayList<>(List.of("scheduled"))),
                        new PrimaryForecastAgreementRequiredTitleRule("primary forecast agreement needs a value"),
                        new PrimaryForecastAgreementNameLengthRule(3600),
                        new PrimaryForecastAgreementSummaryLengthRule(255))));
    }
}
