package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedNexusCycleRules {
    private BatchedNexusCycleRules() {}

    public static BatchedNexusCycleValidator defaultBatchedNexusCycleValidator() {
        return new BatchedNexusCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedNexusCycleValueDateRangeRule(80, 255),
                        new BatchedNexusCycleRequiredCodeRule("batched nexus cycle needs an entry"),
                        new BatchedNexusCycleRequiredSegmentRule("batched nexus cycle needs a value"),
                        new BatchedNexusCycleCodeLengthRule(32),
                        new BatchedNexusCycleLabelLengthRule(64))));
    }
}
