package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCollateralBundleEngines {
    private BatchedCollateralBundleEngines() {}

    public static BatchedCollateralBundleEngine defaultBatchedCollateralBundleEngine(Registry flags) {
        return new BatchedCollateralBundleEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedCollateralBundleAdjuster(
                                new ArrayList<>(List.of(6793.0, 7348.0)),
                                new ArrayList<>(List.of(1.03, 0.9))),
                        new NameBatchedCollateralBundleAdjuster(new HashMap<>(Map.of("east", 0.99))),
                        new PercentBatchedCollateralBundleAdjuster(6.5),
                        new FlaggedBatchedCollateralBundleAdjuster(flags, "batched-collateral-bundle-seasonal", -3.6),
                        new BatchedCollateralBundleScoreOffsetAdjuster(2.0))),
                new ArrayList<>(),
                3.8,
                73991.8);
    }
}
