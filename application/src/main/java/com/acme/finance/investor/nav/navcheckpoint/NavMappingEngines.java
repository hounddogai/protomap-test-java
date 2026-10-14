package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavMappingEngines {
    private NavMappingEngines() {}

    public static NavMappingEngine defaultNavMappingEngine(Registry flags) {
        return new NavMappingEngine(
                new ArrayList<>(List.of(
                        new NavMappingPriorityOffsetAdjuster(1.4),
                        new PercentNavMappingAdjuster(-17.8),
                        new FlaggedNavMappingAdjuster(flags, "nav-mapping-legacy", -7.3))),
                new ArrayList<>(),
                1.6,
                48391.4);
    }
}
