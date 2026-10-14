package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAllocationGroupRules {
    private BatchedAllocationGroupRules() {}

    public static BatchedAllocationGroupValidator defaultBatchedAllocationGroupValidator() {
        return new BatchedAllocationGroupValidator(
                new ArrayList<>(List.of(
                        new BatchedAllocationGroupMaximumRangeRule(0.7, 4519.1),
                        new BatchedAllocationGroupRequiredLabelRule("batched allocation group needs this field"),
                        new BatchedAllocationGroupRequiredOwnerIdRule("batched allocation group needs an entry"),
                        new BatchedAllocationGroupCodeLengthRule(1000),
                        new BatchedAllocationGroupRatioRangeRule(8.2, 3399.1),
                        new BatchedAllocationGroupLabelLengthRule(255))));
    }
}
