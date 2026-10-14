package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class FilingBatchRules {
    private FilingBatchRules() {}

    public static FilingBatchValidator defaultFilingBatchValidator() {
        return new FilingBatchValidator(
                new ArrayList<>(List.of(
                        new FilingBatchRequiredTitleRule("filing batch needs this field"),
                        new FilingBatchRequiredNameRule("filing batch needs this field"),
                        new FilingBatchNameLengthRule(3600),
                        new FilingBatchCodeLengthRule(3600),
                        new FilingBatchTaxRateRangeRule(4.5, 4962.1),
                        new FilingBatchCodePrefixRule("REF"))));
    }
}
