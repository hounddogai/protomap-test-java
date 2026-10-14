package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public final class ForecastPolicyRules {
    private ForecastPolicyRules() {}

    public static ForecastPolicyValidator defaultForecastPolicyValidator() {
        return new ForecastPolicyValidator(
                new ArrayList<>(List.of(
                        new ForecastPolicyAttemptsRangeRule(80, 3600),
                        new ForecastPolicyTitleLengthRule(86400),
                        new ForecastPolicyCodePrefixRule("X"),
                        new ForecastPolicyTimezoneLengthRule(80),
                        new ForecastPolicyRequiredTimezoneRule("forecast policy needs an entry"))));
    }
}
