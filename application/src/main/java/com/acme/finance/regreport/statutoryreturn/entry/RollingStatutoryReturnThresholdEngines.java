package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingStatutoryReturnThresholdEngines {
    private RollingStatutoryReturnThresholdEngines() {}

    public static RollingStatutoryReturnThresholdEngine defaultRollingStatutoryReturnThresholdEngine() {
        return new RollingStatutoryReturnThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentRollingStatutoryReturnThresholdAdjuster(-5.5),
                        new RegionRollingStatutoryReturnThresholdAdjuster(
                                new HashMap<>(Map.of("east", 1.32, "central", 0.9, "south", 1.0))),
                        new RollingStatutoryReturnThresholdMinimumOffsetAdjuster(0.65))),
                new ArrayList<>(),
                3.3,
                74926.3);
    }
}
