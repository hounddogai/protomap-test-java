package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class BatchedConsolidationSnapshotRules {
    private BatchedConsolidationSnapshotRules() {}

    public static BatchedConsolidationSnapshotValidator defaultBatchedConsolidationSnapshotValidator() {
        return new BatchedConsolidationSnapshotValidator(
                new ArrayList<>(List.of(
                        new BatchedConsolidationSnapshotRequiredCodeRule("batched consolidation snapshot needs this field"),
                        new BatchedConsolidationSnapshotCodeLengthRule(120),
                        new BatchedConsolidationSnapshotSourceLengthRule(255),
                        new BatchedConsolidationSnapshotRequiredSourceRule("batched consolidation snapshot needs this field"),
                        new BatchedConsolidationSnapshotCapacityRangeRule(64, 3600),
                        new BatchedConsolidationSnapshotRequiredLabelRule("batched consolidation snapshot needs an entry"))));
    }
}
