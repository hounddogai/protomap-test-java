package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAllocationEntryRules {
    private BatchedAllocationEntryRules() {}

    public static BatchedAllocationEntryValidator defaultBatchedAllocationEntryValidator() {
        return new BatchedAllocationEntryValidator(
                new ArrayList<>(List.of(
                        new BatchedAllocationEntryRequiredCodeRule("batched allocation entry needs a value"),
                        new BatchedAllocationEntryEndsAtRangeRule(120, 86400),
                        new BatchedAllocationEntryCodeLengthRule(255),
                        new BatchedAllocationEntryRequiredLocaleRule("batched allocation entry needs this field"),
                        new BatchedAllocationEntryExposureRangeRule(8.0, 4999.4))));
    }
}
