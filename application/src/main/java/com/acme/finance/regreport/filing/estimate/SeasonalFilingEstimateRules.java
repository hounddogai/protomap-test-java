package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingEstimateRules {
    private SeasonalFilingEstimateRules() {}

    public static SeasonalFilingEstimateValidator defaultSeasonalFilingEstimateValidator() {
        return new SeasonalFilingEstimateValidator(
                new ArrayList<>(List.of(
                        new SeasonalFilingEstimateTitleLengthRule(255),
                        new SeasonalFilingEstimateReviewerLengthRule(86400),
                        new SeasonalFilingEstimateCodePrefixRule("ACM"),
                        new SeasonalFilingEstimateCodeLengthRule(86400),
                        new SeasonalFilingEstimateRequiredReviewerRule("seasonal filing estimate needs an entry"))));
    }
}
