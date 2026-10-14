package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitManifestEngines {
    private SpendLimitManifestEngines() {}

    public static SpendLimitManifestEngine defaultSpendLimitManifestEngine() {
        return new SpendLimitManifestEngine(
                new ArrayList<>(List.of(
                        new PercentSpendLimitManifestAdjuster(0.2),
                        new MinimumSpendLimitManifestAdjuster(44.5),
                        new RoundingSpendLimitManifestAdjuster(0.1),
                        new SpendLimitManifestMarginOffsetAdjuster(1.32))),
                new ArrayList<>(),
                1.7,
                57110.2);
    }
}
