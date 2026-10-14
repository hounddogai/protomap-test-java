package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnBatchRules {
    private TaxReturnBatchRules() {}

    public static TaxReturnBatchValidator defaultTaxReturnBatchValidator() {
        return new TaxReturnBatchValidator(
                new ArrayList<>(List.of(
                        new TaxReturnBatchReviewerLengthRule(1000),
                        new TaxReturnBatchLabelLengthRule(1000),
                        new TaxReturnBatchAmountRangeRule(8.7, 1056.4),
                        new TaxReturnBatchRequiredLabelRule("tax return batch needs an entry"),
                        new TaxReturnBatchAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new TaxReturnBatchTagsLimitRule(255, new ArrayList<>()))));
    }
}
