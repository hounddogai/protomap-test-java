package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionMappingEngines {
    private DistributionMappingEngines() {}

    public static DistributionMappingEngine defaultDistributionMappingEngine(Registry flags) {
        return new DistributionMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingDistributionMappingAdjuster(0.5),
                        new MinimumDistributionMappingAdjuster(46.6),
                        new FlaggedDistributionMappingAdjuster(flags, "distribution-mapping-legacy", -1.3),
                        new TitleDistributionMappingAdjuster(new HashMap<>(Map.of("central", 1.05, "north", 0.88))),
                        new TieredDistributionMappingAdjuster(
                                new ArrayList<>(List.of(1197.0, 8425.0)),
                                new ArrayList<>(List.of(0.88, 1.0))),
                        new CapDistributionMappingAdjuster(28320.0))),
                new ArrayList<>(),
                2.5,
                70547.4);
    }
}
