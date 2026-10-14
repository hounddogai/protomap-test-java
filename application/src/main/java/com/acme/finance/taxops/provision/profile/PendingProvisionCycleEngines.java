package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingProvisionCycleEngines {
    private PendingProvisionCycleEngines() {}

    public static PendingProvisionCycleEngine defaultPendingProvisionCycleEngine() {
        return new PendingProvisionCycleEngine(
                new ArrayList<>(List.of(
                        new RegionPendingProvisionCycleAdjuster(
                                new HashMap<>(Map.of("central", 0.78, "south", 0.83, "retail", 0.97))),
                        new PendingProvisionCycleFxRateOffsetAdjuster(1.83),
                        new CapPendingProvisionCycleAdjuster(46581.0),
                        new RoundingPendingProvisionCycleAdjuster(1.0))),
                new ArrayList<>(),
                2.7,
                56589.0);
    }
}
