package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingVariancePolicyEngines {
    private PendingVariancePolicyEngines() {}

    public static PendingVariancePolicyEngine defaultPendingVariancePolicyEngine() {
        return new PendingVariancePolicyEngine(
                new ArrayList<>(List.of(
                        new PercentPendingVariancePolicyAdjuster(-8.2),
                        new CategoryPendingVariancePolicyAdjuster(
                                new HashMap<>(Map.of("retail", 1.25, "central", 0.92, "north", 0.94))),
                        new MinimumPendingVariancePolicyAdjuster(21.5),
                        new CapPendingVariancePolicyAdjuster(19991.0),
                        new PendingVariancePolicyInterestRateOffsetAdjuster(0.37))),
                new ArrayList<>(),
                3.2,
                82137.3);
    }
}
