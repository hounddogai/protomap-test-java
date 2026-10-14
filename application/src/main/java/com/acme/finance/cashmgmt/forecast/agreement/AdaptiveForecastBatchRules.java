package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveForecastBatchRules {
    private AdaptiveForecastBatchRules() {}

    public static AdaptiveForecastBatchValidator defaultAdaptiveForecastBatchValidator() {
        return new AdaptiveForecastBatchValidator(
                new ArrayList<>(List.of(
                        new AdaptiveForecastBatchLabelLengthRule(32),
                        new AdaptiveForecastBatchCodeLengthRule(64),
                        new AdaptiveForecastBatchRequiredNameRule("adaptive forecast batch needs this field"),
                        new AdaptiveForecastBatchRequiredFiscalPeriodRule("adaptive forecast batch needs an entry"),
                        new AdaptiveForecastBatchNameLengthRule(80),
                        new AdaptiveForecastBatchFiscalPeriodLengthRule(64))));
    }
}
