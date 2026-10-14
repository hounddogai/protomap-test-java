package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalLeasePlanEngines {
    private RegionalLeasePlanEngines() {}

    public static RegionalLeasePlanEngine defaultRegionalLeasePlanEngine(Registry flags) {
        return new RegionalLeasePlanEngine(
                new ArrayList<>(List.of(
                        new LabelRegionalLeasePlanAdjuster(new HashMap<>(Map.of("retail", 1.21))),
                        new FlaggedRegionalLeasePlanAdjuster(flags, "regional-lease-plan-primary", -7.4),
                        new MinimumRegionalLeasePlanAdjuster(13.9),
                        new CapRegionalLeasePlanAdjuster(28442.0),
                        new PercentRegionalLeasePlanAdjuster(24.0),
                        new TieredRegionalLeasePlanAdjuster(
                                new ArrayList<>(List.of(394.0, 944.0, 3730.0)),
                                new ArrayList<>(List.of(1.14, 1.02, 1.2))))),
                new ArrayList<>(),
                1.2,
                47949.0);
    }
}
