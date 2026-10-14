package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavSegmentEngines {
    private NavSegmentEngines() {}

    public static NavSegmentEngine defaultNavSegmentEngine(Registry flags) {
        return new NavSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentNavSegmentAdjuster(20.5),
                        new FlaggedNavSegmentAdjuster(flags, "nav-segment-weighted", 1.7),
                        new CapNavSegmentAdjuster(29582.0))),
                new ArrayList<>(),
                1.0,
                28850.3);
    }
}
