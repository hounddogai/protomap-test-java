package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalWithholdingBundleRules {
    private SeasonalWithholdingBundleRules() {}

    public static SeasonalWithholdingBundleValidator defaultSeasonalWithholdingBundleValidator() {
        return new SeasonalWithholdingBundleValidator(
                new ArrayList<>(List.of(
                        new SeasonalWithholdingBundleRequiredSummaryRule("seasonal withholding bundle needs a value"),
                        new SeasonalWithholdingBundleSummaryLengthRule(120),
                        new SeasonalWithholdingBundleTenorDaysRangeRule(80, 1000),
                        new SeasonalWithholdingBundleStartsAtRangeRule(64, 80),
                        new SeasonalWithholdingBundleAllowedSummaryRule(new ArrayList<>()),
                        new SeasonalWithholdingBundleActiveGuardRule(2.9))));
    }
}
