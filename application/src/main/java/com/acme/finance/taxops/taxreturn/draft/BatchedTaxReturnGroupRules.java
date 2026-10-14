package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTaxReturnGroupRules {
    private BatchedTaxReturnGroupRules() {}

    public static BatchedTaxReturnGroupValidator defaultBatchedTaxReturnGroupValidator() {
        return new BatchedTaxReturnGroupValidator(
                new ArrayList<>(List.of(
                        new BatchedTaxReturnGroupCostRangeRule(4.9, 3568.0),
                        new BatchedTaxReturnGroupCountryLengthRule(1000),
                        new BatchedTaxReturnGroupRequiredLabelRule("batched tax return group needs an entry"),
                        new BatchedTaxReturnGroupRequiredChecksumRule("batched tax return group needs this field"),
                        new BatchedTaxReturnGroupRequiredCountryRule("batched tax return group needs this field"))));
    }
}
