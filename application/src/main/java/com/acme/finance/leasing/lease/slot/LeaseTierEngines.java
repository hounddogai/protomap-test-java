package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseTierEngines {
    private LeaseTierEngines() {}

    public static LeaseTierEngine defaultLeaseTierEngine(Registry flags) {
        return new LeaseTierEngine(
                new ArrayList<>(List.of(
                        new RoundingLeaseTierAdjuster(0.1),
                        new RegionLeaseTierAdjuster(new HashMap<>(Map.of("retail", 0.76, "west", 0.84, "north", 1.1))),
                        new PercentLeaseTierAdjuster(-18.0),
                        new MinimumLeaseTierAdjuster(3.9),
                        new FlaggedLeaseTierAdjuster(flags, "lease-tier-seasonal", 9.5),
                        new CapLeaseTierAdjuster(3470.0))),
                new ArrayList<>(),
                4.1,
                82792.6);
    }
}
