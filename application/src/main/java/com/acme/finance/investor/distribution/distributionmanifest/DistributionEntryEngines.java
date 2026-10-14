package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionEntryEngines {
    private DistributionEntryEngines() {}

    public static DistributionEntryEngine defaultDistributionEntryEngine() {
        return new DistributionEntryEngine(
                new ArrayList<>(List.of(
                        new PercentDistributionEntryAdjuster(-11.7),
                        new CapDistributionEntryAdjuster(37877.0),
                        new RoundingDistributionEntryAdjuster(1.0),
                        new TitleDistributionEntryAdjuster(new HashMap<>(Map.of("west", 1.09, "north", 1.25))),
                        new MinimumDistributionEntryAdjuster(45.7))),
                new ArrayList<>(),
                0.9,
                60268.6);
    }
}
