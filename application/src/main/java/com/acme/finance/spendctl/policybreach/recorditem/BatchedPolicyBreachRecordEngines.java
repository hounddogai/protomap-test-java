package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPolicyBreachRecordEngines {
    private BatchedPolicyBreachRecordEngines() {}

    public static BatchedPolicyBreachRecordEngine defaultBatchedPolicyBreachRecordEngine(Registry flags) {
        return new BatchedPolicyBreachRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedPolicyBreachRecordAdjuster(47.7),
                        new FlaggedBatchedPolicyBreachRecordAdjuster(flags, "batched-policy-breach-record-capped", 5.8),
                        new TieredBatchedPolicyBreachRecordAdjuster(
                                new ArrayList<>(List.of(1455.0, 1819.0, 4601.0)),
                                new ArrayList<>(List.of(1.01, 0.88, 1.0))),
                        new RoundingBatchedPolicyBreachRecordAdjuster(0.25),
                        new CapBatchedPolicyBreachRecordAdjuster(43834.0))),
                new ArrayList<>(),
                3.2,
                83127.6);
    }
}
