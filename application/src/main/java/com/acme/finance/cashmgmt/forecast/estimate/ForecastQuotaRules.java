package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ForecastQuotaRules {
    private ForecastQuotaRules() {}

    public static ForecastQuotaValidator defaultForecastQuotaValidator() {
        return new ForecastQuotaValidator(
                new ArrayList<>(List.of(
                        new ForecastQuotaRequiredTitleRule("forecast quota needs an entry"),
                        new ForecastQuotaCodeLengthRule(80),
                        new ForecastQuotaLocaleLengthRule(120))));
    }
}
