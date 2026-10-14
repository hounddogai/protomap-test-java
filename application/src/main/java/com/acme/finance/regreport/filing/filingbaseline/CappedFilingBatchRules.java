package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public final class CappedFilingBatchRules {
    private CappedFilingBatchRules() {}

    public static CappedFilingBatchValidator defaultCappedFilingBatchValidator() {
        return new CappedFilingBatchValidator(
                new ArrayList<>(List.of(
                        new CappedFilingBatchSequenceRangeRule(32, 80),
                        new CappedFilingBatchTitleLengthRule(255),
                        new CappedFilingBatchCodePrefixRule("REF"),
                        new CappedFilingBatchRequiredTitleRule("capped filing batch needs a value"))));
    }
}
