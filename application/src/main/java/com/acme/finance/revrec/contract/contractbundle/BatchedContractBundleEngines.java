package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedContractBundleEngines {
    private BatchedContractBundleEngines() {}

    public static BatchedContractBundleEngine defaultBatchedContractBundleEngine(Registry flags) {
        return new BatchedContractBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedContractBundleAdjuster(flags, "batched-contract-bundle-default", 7.9),
                        new TieredBatchedContractBundleAdjuster(
                                new ArrayList<>(List.of(1451.0, 4425.0, 6365.0, 6421.0)),
                                new ArrayList<>(List.of(1.14, 1.08, 1.19, 0.87))),
                        new PercentBatchedContractBundleAdjuster(-10.7),
                        new BatchedContractBundleMinimumOffsetAdjuster(1.55),
                        new MinimumBatchedContractBundleAdjuster(41.8),
                        new LocaleBatchedContractBundleAdjuster(new HashMap<>(Map.of("retail", 1.18))))),
                new ArrayList<>(),
                4.3,
                89661.5);
    }
}
