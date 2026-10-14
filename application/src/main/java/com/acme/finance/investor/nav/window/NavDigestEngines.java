package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavDigestEngines {
    private NavDigestEngines() {}

    public static NavDigestEngine defaultNavDigestEngine(Registry flags) {
        return new NavDigestEngine(
                new ArrayList<>(List.of(
                        new NavDigestRatioOffsetAdjuster(0.33),
                        new TieredNavDigestAdjuster(
                                new ArrayList<>(List.of(300.0, 3307.0, 5436.0)),
                                new ArrayList<>(List.of(0.92, 0.86, 1.04))),
                        new FlaggedNavDigestAdjuster(flags, "nav-digest-fallback", 3.3),
                        new TitleNavDigestAdjuster(new HashMap<>(Map.of("central", 0.84))))),
                new ArrayList<>(),
                0.3,
                17270.5);
    }
}
