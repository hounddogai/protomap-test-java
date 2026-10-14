package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedNavExceptionEngines {
    private WeightedNavExceptionEngines() {}

    public static WeightedNavExceptionEngine defaultWeightedNavExceptionEngine(Registry flags) {
        return new WeightedNavExceptionEngine(
                new ArrayList<>(List.of(
                        new CapWeightedNavExceptionAdjuster(14749.0),
                        new MinimumWeightedNavExceptionAdjuster(20.4),
                        new TieredWeightedNavExceptionAdjuster(
                                new ArrayList<>(List.of(4477.0, 5688.0)),
                                new ArrayList<>(List.of(1.18, 0.93))),
                        new FlaggedWeightedNavExceptionAdjuster(flags, "weighted-nav-exception-primary", 9.9))),
                new ArrayList<>(),
                3.7,
                93566.7);
    }
}
