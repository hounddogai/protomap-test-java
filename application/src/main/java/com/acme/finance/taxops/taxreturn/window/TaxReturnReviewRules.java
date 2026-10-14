package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnReviewRules {
    private TaxReturnReviewRules() {}

    public static TaxReturnReviewValidator defaultTaxReturnReviewValidator() {
        return new TaxReturnReviewValidator(
                new ArrayList<>(List.of(
                        new TaxReturnReviewRequiredNameRule("tax return review needs a value"),
                        new TaxReturnReviewInterestRateRangeRule(2.0, 1361.5),
                        new TaxReturnReviewCodeLengthRule(32))));
    }
}
