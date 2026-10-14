package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultRenewalAssignmentEngines {
    private DefaultRenewalAssignmentEngines() {}

    public static DefaultRenewalAssignmentEngine defaultDefaultRenewalAssignmentEngine() {
        return new DefaultRenewalAssignmentEngine(
                new ArrayList<>(List.of(
                        new CountryDefaultRenewalAssignmentAdjuster(
                                new HashMap<>(Map.of("south", 0.87, "retail", 1.27, "east", 1.24))),
                        new DefaultRenewalAssignmentCostOffsetAdjuster(1.49),
                        new CapDefaultRenewalAssignmentAdjuster(22532.0),
                        new MinimumDefaultRenewalAssignmentAdjuster(39.9),
                        new RoundingDefaultRenewalAssignmentAdjuster(1.0))),
                new ArrayList<>(),
                4.1,
                60991.6);
    }
}
