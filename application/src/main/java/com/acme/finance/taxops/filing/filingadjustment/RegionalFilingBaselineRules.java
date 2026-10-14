package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFilingBaselineRules {
    private RegionalFilingBaselineRules() {}

    public static RegionalFilingBaselineValidator defaultRegionalFilingBaselineValidator() {
        return new RegionalFilingBaselineValidator(
                new ArrayList<>(List.of(
                        new RegionalFilingBaselineRetriesRangeRule(32, 80),
                        new RegionalFilingBaselineNameLengthRule(120),
                        new RegionalFilingBaselineCodeLengthRule(120))));
    }
}
