package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavEstimateEngines {
    private NavEstimateEngines() {}

    public static NavEstimateEngine defaultNavEstimateEngine(Registry flags) {
        return new NavEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingNavEstimateAdjuster(5.0),
                        new FlaggedNavEstimateAdjuster(flags, "nav-estimate-tiered", 6.9),
                        new CapNavEstimateAdjuster(32619.0),
                        new TieredNavEstimateAdjuster(
                                new ArrayList<>(List.of(3668.0, 4203.0, 4503.0, 8720.0)),
                                new ArrayList<>(List.of(1.0, 1.16, 0.95, 1.13))))),
                new ArrayList<>(),
                2.2,
                77337.7);
    }
}
