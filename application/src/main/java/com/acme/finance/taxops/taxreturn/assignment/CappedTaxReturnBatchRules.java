package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class CappedTaxReturnBatchRules {
    private CappedTaxReturnBatchRules() {}

    public static CappedTaxReturnBatchValidator defaultCappedTaxReturnBatchValidator() {
        return new CappedTaxReturnBatchValidator(
                new ArrayList<>(List.of(
                        new CappedTaxReturnBatchLabelLengthRule(120),
                        new CappedTaxReturnBatchRequiredLabelRule("capped tax return batch needs an entry"),
                        new CappedTaxReturnBatchAttemptsRangeRule(120, 1000))));
    }
}
