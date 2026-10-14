package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalSpendLimitManifestEngines {
    private RegionalSpendLimitManifestEngines() {}

    public static RegionalSpendLimitManifestEngine defaultRegionalSpendLimitManifestEngine() {
        return new RegionalSpendLimitManifestEngine(
                new ArrayList<>(List.of(
                        new PercentRegionalSpendLimitManifestAdjuster(-14.5),
                        new MinimumRegionalSpendLimitManifestAdjuster(27.2),
                        new RoundingRegionalSpendLimitManifestAdjuster(0.25))),
                new ArrayList<>(),
                2.5,
                14248.5);
    }
}
