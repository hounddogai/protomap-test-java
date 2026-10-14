package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPoolSlotRules {
    private BatchedPoolSlotRules() {}

    public static BatchedPoolSlotValidator defaultBatchedPoolSlotValidator() {
        return new BatchedPoolSlotValidator(
                new ArrayList<>(List.of(
                        new BatchedPoolSlotNameLengthRule(1000),
                        new BatchedPoolSlotAllowedNameRule(new ArrayList<>(List.of("scheduled", "adaptive"))),
                        new BatchedPoolSlotRequiredLabelRule("batched pool slot needs this field"))));
    }
}
