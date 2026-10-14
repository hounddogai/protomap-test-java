package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimarySpendLimitDigestEngines {
    private PrimarySpendLimitDigestEngines() {}

    public static PrimarySpendLimitDigestEngine defaultPrimarySpendLimitDigestEngine(Registry flags) {
        return new PrimarySpendLimitDigestEngine(
                new ArrayList<>(List.of(
                        new TieredPrimarySpendLimitDigestAdjuster(
                                new ArrayList<>(List.of(7680.0, 7922.0, 8784.0, 9244.0)),
                                new ArrayList<>(List.of(0.89, 1.1, 1.05, 0.83))),
                        new PrimarySpendLimitDigestCeilingOffsetAdjuster(0.44),
                        new RoundingPrimarySpendLimitDigestAdjuster(1.0),
                        new MinimumPrimarySpendLimitDigestAdjuster(4.4),
                        new PercentPrimarySpendLimitDigestAdjuster(-24.2),
                        new FlaggedPrimarySpendLimitDigestAdjuster(flags, "primary-spend-limit-digest-batched", -0.2))),
                new ArrayList<>(),
                2.1,
                29138.5);
    }
}
