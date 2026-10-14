package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public final class FilingForecastRules {
    private FilingForecastRules() {}

    public static FilingForecastValidator defaultFilingForecastValidator() {
        return new FilingForecastValidator(
                new ArrayList<>(List.of(
                        new FilingForecastExpiresAtRangeRule(16, 1000),
                        new FilingForecastDurationMinutesRangeRule(3600, 3600),
                        new FilingForecastCodeLengthRule(1000))));
    }
}
