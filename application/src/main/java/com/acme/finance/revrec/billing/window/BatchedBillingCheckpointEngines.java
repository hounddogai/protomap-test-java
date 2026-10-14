package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedBillingCheckpointEngines {
    private BatchedBillingCheckpointEngines() {}

    public static BatchedBillingCheckpointEngine defaultBatchedBillingCheckpointEngine(Registry flags) {
        return new BatchedBillingCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedBillingCheckpointAdjuster(5.0),
                        new LocaleBatchedBillingCheckpointAdjuster(new HashMap<>(Map.of("east", 0.97))),
                        new PercentBatchedBillingCheckpointAdjuster(-21.4),
                        new FlaggedBatchedBillingCheckpointAdjuster(flags, "batched-billing-checkpoint-primary", 8.6),
                        new BatchedBillingCheckpointAttemptsOffsetAdjuster(1.92))),
                new ArrayList<>(),
                1.1,
                69485.9);
    }
}
