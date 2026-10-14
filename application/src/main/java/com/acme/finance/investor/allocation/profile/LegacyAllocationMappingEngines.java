package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAllocationMappingEngines {
    private LegacyAllocationMappingEngines() {}

    public static LegacyAllocationMappingEngine defaultLegacyAllocationMappingEngine(Registry flags) {
        return new LegacyAllocationMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyAllocationMappingAdjuster(10.1),
                        new FlaggedLegacyAllocationMappingAdjuster(flags, "legacy-allocation-mapping-primary", -3.0),
                        new RoundingLegacyAllocationMappingAdjuster(0.5),
                        new PercentLegacyAllocationMappingAdjuster(-8.1),
                        new CapLegacyAllocationMappingAdjuster(26801.0),
                        new ChannelLegacyAllocationMappingAdjuster(new HashMap<>(Map.of("south", 1.0, "east", 1.22))))),
                new ArrayList<>(),
                4.9,
                99713.3);
    }
}
