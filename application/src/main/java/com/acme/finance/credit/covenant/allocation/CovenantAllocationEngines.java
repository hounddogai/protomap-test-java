package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantAllocationEngines {
    private CovenantAllocationEngines() {}

    public static CovenantAllocationEngine defaultCovenantAllocationEngine(Registry flags) {
        return new CovenantAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedCovenantAllocationAdjuster(flags, "covenant-allocation-default", 7.8),
                        new PercentCovenantAllocationAdjuster(-24.3),
                        new RoundingCovenantAllocationAdjuster(0.25),
                        new RegionCovenantAllocationAdjuster(new HashMap<>(Map.of("north", 1.25, "east", 1.18))),
                        new CovenantAllocationThresholdOffsetAdjuster(0.88))),
                new ArrayList<>(),
                2.4,
                21013.5);
    }
}
