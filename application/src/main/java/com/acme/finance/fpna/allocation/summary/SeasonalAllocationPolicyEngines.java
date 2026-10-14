package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalAllocationPolicyEngines {
    private SeasonalAllocationPolicyEngines() {}

    public static SeasonalAllocationPolicyEngine defaultSeasonalAllocationPolicyEngine() {
        return new SeasonalAllocationPolicyEngine(
                new ArrayList<>(List.of(
                        new SeasonalAllocationPolicyDurationMinutesOffsetAdjuster(1.22),
                        new CapSeasonalAllocationPolicyAdjuster(41057.0),
                        new MinimumSeasonalAllocationPolicyAdjuster(25.5),
                        new NameSeasonalAllocationPolicyAdjuster(new HashMap<>(Map.of("online", 0.87, "retail", 0.96))))),
                new ArrayList<>(),
                1.4,
                15981.7);
    }
}
