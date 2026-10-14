package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnBaselineRules {
    private TaxReturnBaselineRules() {}

    public static TaxReturnBaselineValidator defaultTaxReturnBaselineValidator() {
        return new TaxReturnBaselineValidator(
                new ArrayList<>(List.of(
                        new TaxReturnBaselineTitleLengthRule(86400),
                        new TaxReturnBaselineCodeLengthRule(32),
                        new TaxReturnBaselineCostRangeRule(7.2, 3996.6),
                        new TaxReturnBaselineReviewerLengthRule(16),
                        new TaxReturnBaselineCodePrefixRule("OPS"),
                        new TaxReturnBaselineRequiredCodeRule("tax return baseline needs an entry"))));
    }
}
