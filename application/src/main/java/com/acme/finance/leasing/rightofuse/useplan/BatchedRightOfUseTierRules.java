package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public final class BatchedRightOfUseTierRules {
    private BatchedRightOfUseTierRules() {}

    public static BatchedRightOfUseTierValidator defaultBatchedRightOfUseTierValidator() {
        return new BatchedRightOfUseTierValidator(
                new ArrayList<>(List.of(
                        new BatchedRightOfUseTierRateRangeRule(4.3, 1233.0),
                        new BatchedRightOfUseTierRequiredSourceRule("batched right of use tier needs a value"),
                        new BatchedRightOfUseTierRequiredNameRule("batched right of use tier needs a value"))));
    }
}
