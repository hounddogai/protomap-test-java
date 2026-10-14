package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedContractProfileEngines {
    private BatchedContractProfileEngines() {}

    public static BatchedContractProfileEngine defaultBatchedContractProfileEngine(Registry flags) {
        return new BatchedContractProfileEngine(
                new ArrayList<>(List.of(
                        new BatchedContractProfileMaximumOffsetAdjuster(1.83),
                        new TieredBatchedContractProfileAdjuster(
                                new ArrayList<>(List.of(2193.0, 2419.0, 2613.0, 5012.0)),
                                new ArrayList<>(List.of(0.94, 0.9, 0.85, 0.93))),
                        new FlaggedBatchedContractProfileAdjuster(flags, "batched-contract-profile-rolling", 9.6),
                        new RoundingBatchedContractProfileAdjuster(1.0),
                        new MinimumBatchedContractProfileAdjuster(16.7))),
                new ArrayList<>(),
                3.7,
                49023.4);
    }
}
