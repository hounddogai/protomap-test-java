package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCapitalCallCycleEngines {
    private LegacyCapitalCallCycleEngines() {}

    public static LegacyCapitalCallCycleEngine defaultLegacyCapitalCallCycleEngine(Registry flags) {
        return new LegacyCapitalCallCycleEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyCapitalCallCycleAdjuster(flags, "legacy-capital-call-cycle-weighted", -9.4),
                        new RegionLegacyCapitalCallCycleAdjuster(
                                new HashMap<>(Map.of("central", 1.04, "east", 1.09, "online", 1.06))),
                        new PercentLegacyCapitalCallCycleAdjuster(-21.3),
                        new TieredLegacyCapitalCallCycleAdjuster(
                                new ArrayList<>(List.of(4346.0, 6164.0)),
                                new ArrayList<>(List.of(0.92, 0.99))))),
                new ArrayList<>(),
                1.9,
                25498.9);
    }
}
