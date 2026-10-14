package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingEstimateRules {
    private SeasonalFilingEstimateRules() {}

    public static SeasonalFilingEstimateValidator defaultSeasonalFilingEstimateValidator() {
        return new SeasonalFilingEstimateValidator(
                new ArrayList<>(List.of(
                        new SeasonalFilingEstimateRateRangeRule(4.8, 4966.1),
                        new SeasonalFilingEstimateCodeLengthRule(1000),
                        new SeasonalFilingEstimateCodePrefixRule("Q"),
                        new SeasonalFilingEstimateAllowedTitleRule(new ArrayList<>()),
                        new SeasonalFilingEstimateTitleLengthRule(120))));
    }
}
