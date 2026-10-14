package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingForecastRules {
    private WithholdingForecastRules() {}

    public static WithholdingForecastValidator defaultWithholdingForecastValidator() {
        return new WithholdingForecastValidator(
                new ArrayList<>(List.of(
                        new WithholdingForecastTenorDaysRangeRule(3600, 86400),
                        new WithholdingForecastCodePrefixRule("OPS"),
                        new WithholdingForecastRequiredReviewerRule("withholding forecast needs this field"),
                        new WithholdingForecastValueDateRangeRule(16, 86400))));
    }
}
