package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDistributionAssignmentEngines {
    private StrictDistributionAssignmentEngines() {}

    public static StrictDistributionAssignmentEngine defaultStrictDistributionAssignmentEngine() {
        return new StrictDistributionAssignmentEngine(
                new ArrayList<>(List.of(
                        new StrictDistributionAssignmentMaximumOffsetAdjuster(1.82),
                        new CountryStrictDistributionAssignmentAdjuster(new HashMap<>(Map.of("central", 1.08, "north", 1.3))),
                        new TieredStrictDistributionAssignmentAdjuster(
                                new ArrayList<>(List.of(2226.0, 3960.0, 4978.0)),
                                new ArrayList<>(List.of(1.19, 1.14, 0.99))),
                        new MinimumStrictDistributionAssignmentAdjuster(32.2),
                        new PercentStrictDistributionAssignmentAdjuster(5.0))),
                new ArrayList<>(),
                3.4,
                25458.1);
    }
}
