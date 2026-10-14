package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPolicyBreachOverrideEngines {
    private BatchedPolicyBreachOverrideEngines() {}

    public static BatchedPolicyBreachOverrideEngine defaultBatchedPolicyBreachOverrideEngine(Registry flags) {
        return new BatchedPolicyBreachOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedPolicyBreachOverrideAdjuster(45.0),
                        new BatchedPolicyBreachOverrideEndsAtOffsetAdjuster(1.88),
                        new FlaggedBatchedPolicyBreachOverrideAdjuster(flags, "batched-policy-breach-override-batched", 4.9),
                        new TieredBatchedPolicyBreachOverrideAdjuster(
                                new ArrayList<>(List.of(2054.0, 2581.0, 5031.0)),
                                new ArrayList<>(List.of(1.06, 1.03, 1.02))),
                        new CapBatchedPolicyBreachOverrideAdjuster(21873.0))),
                new ArrayList<>(),
                0.7,
                17316.4);
    }
}
