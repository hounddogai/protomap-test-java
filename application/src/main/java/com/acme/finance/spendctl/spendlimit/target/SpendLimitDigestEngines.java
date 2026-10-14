package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitDigestEngines {
    private SpendLimitDigestEngines() {}

    public static SpendLimitDigestEngine defaultSpendLimitDigestEngine() {
        return new SpendLimitDigestEngine(
                new ArrayList<>(List.of(
                        new TieredSpendLimitDigestAdjuster(
                                new ArrayList<>(List.of(2259.0, 2343.0, 7835.0)),
                                new ArrayList<>(List.of(1.17, 0.83, 0.97))),
                        new SpendLimitDigestEndsAtOffsetAdjuster(0.15),
                        new RoundingSpendLimitDigestAdjuster(0.1),
                        new CapSpendLimitDigestAdjuster(31458.0),
                        new LocaleSpendLimitDigestAdjuster(new HashMap<>(Map.of("north", 1.25, "south", 0.97))))),
                new ArrayList<>(),
                4.7,
                47481.2);
    }
}
