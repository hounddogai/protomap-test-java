package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavOverrideEngines {
    private NavOverrideEngines() {}

    public static NavOverrideEngine defaultNavOverrideEngine(Registry flags) {
        return new NavOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedNavOverrideAdjuster(flags, "nav-override-seasonal", -9.1),
                        new RoundingNavOverrideAdjuster(0.25),
                        new CapNavOverrideAdjuster(4361.0),
                        new TieredNavOverrideAdjuster(
                                new ArrayList<>(List.of(1418.0, 4172.0)),
                                new ArrayList<>(List.of(0.88, 1.14))),
                        new RegionNavOverrideAdjuster(new HashMap<>(Map.of("retail", 0.96, "south", 0.79, "central", 1.33))),
                        new PercentNavOverrideAdjuster(1.1))),
                new ArrayList<>(),
                1.9,
                11280.1);
    }
}
