package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavBaselineEngines {
    private NavBaselineEngines() {}

    public static NavBaselineEngine defaultNavBaselineEngine(Registry flags) {
        return new NavBaselineEngine(
                new ArrayList<>(List.of(
                        new CapNavBaselineAdjuster(15904.0),
                        new RoundingNavBaselineAdjuster(1.0),
                        new PercentNavBaselineAdjuster(3.4),
                        new FlaggedNavBaselineAdjuster(flags, "nav-baseline-legacy", 5.6))),
                new ArrayList<>(),
                4.5,
                41592.4);
    }
}
