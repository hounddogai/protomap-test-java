package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedNavEntryEngines {
    private WeightedNavEntryEngines() {}

    public static WeightedNavEntryEngine defaultWeightedNavEntryEngine(Registry flags) {
        return new WeightedNavEntryEngine(
                new ArrayList<>(List.of(
                        new WeightedNavEntryQuantityOffsetAdjuster(0.51),
                        new TieredWeightedNavEntryAdjuster(
                                new ArrayList<>(List.of(7289.0, 7407.0)),
                                new ArrayList<>(List.of(1.18, 0.81))),
                        new MinimumWeightedNavEntryAdjuster(17.5),
                        new FlaggedWeightedNavEntryAdjuster(flags, "weighted-nav-entry-fallback", 9.6))),
                new ArrayList<>(),
                4.1,
                73500.7);
    }
}
