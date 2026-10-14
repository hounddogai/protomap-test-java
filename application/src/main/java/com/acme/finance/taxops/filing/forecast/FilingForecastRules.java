package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;
import java.util.List;

public final class FilingForecastRules {
    private FilingForecastRules() {}

    public static FilingForecastValidator defaultFilingForecastValidator() {
        return new FilingForecastValidator(
                new ArrayList<>(List.of(
                        new FilingForecastAttemptsRangeRule(16, 80),
                        new FilingForecastCountryLengthRule(255),
                        new FilingForecastCodeLengthRule(3600),
                        new FilingForecastFloorValueRangeRule(3.1, 4900.5),
                        new FilingForecastRequiredLabelRule("filing forecast needs a value"))));
    }
}
