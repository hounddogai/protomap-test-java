package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTaxLotAllocationRules {
    private BatchedTaxLotAllocationRules() {}

    public static BatchedTaxLotAllocationValidator defaultBatchedTaxLotAllocationValidator() {
        return new BatchedTaxLotAllocationValidator(
                new ArrayList<>(List.of(
                        new BatchedTaxLotAllocationGlAccountLengthRule(255),
                        new BatchedTaxLotAllocationCreatedAtRangeRule(255, 1000),
                        new BatchedTaxLotAllocationCeilingRangeRule(2.1, 1873.3),
                        new BatchedTaxLotAllocationAllowedNameRule(new ArrayList<>(List.of("batched", "batched"))))));
    }
}
