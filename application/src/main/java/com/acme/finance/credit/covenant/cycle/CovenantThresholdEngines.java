package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantThresholdEngines {
    private CovenantThresholdEngines() {}

    public static CovenantThresholdEngine defaultCovenantThresholdEngine(Registry flags) {
        return new CovenantThresholdEngine(
                new ArrayList<>(List.of(
                        new MinimumCovenantThresholdAdjuster(13.1),
                        new FlaggedCovenantThresholdAdjuster(flags, "covenant-threshold-legacy", 5.5),
                        new RegionCovenantThresholdAdjuster(new HashMap<>(Map.of("east", 1.34, "central", 1.07))),
                        new RoundingCovenantThresholdAdjuster(0.05),
                        new PercentCovenantThresholdAdjuster(19.7),
                        new CapCovenantThresholdAdjuster(45570.0))),
                new ArrayList<>(),
                3.1,
                44287.2);
    }
}
