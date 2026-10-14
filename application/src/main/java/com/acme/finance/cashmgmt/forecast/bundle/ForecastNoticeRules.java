package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ForecastNoticeRules {
    private ForecastNoticeRules() {}

    public static ForecastNoticeValidator defaultForecastNoticeValidator() {
        return new ForecastNoticeValidator(
                new ArrayList<>(List.of(
                        new ForecastNoticeRequiredContactEmailRule("forecast notice needs a value"),
                        new ForecastNoticeCodeLengthRule(16),
                        new ForecastNoticeRequiredLabelRule("forecast notice needs this field"),
                        new ForecastNoticeRequiredCodeRule("forecast notice needs an entry"),
                        new ForecastNoticeContactEmailLengthRule(1000))));
    }
}
