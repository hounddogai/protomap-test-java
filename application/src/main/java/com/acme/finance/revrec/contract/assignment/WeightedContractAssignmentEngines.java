package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedContractAssignmentEngines {
    private WeightedContractAssignmentEngines() {}

    public static WeightedContractAssignmentEngine defaultWeightedContractAssignmentEngine() {
        return new WeightedContractAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedContractAssignmentAdjuster(0.25),
                        new WeightedContractAssignmentInterestRateOffsetAdjuster(0.23),
                        new CapWeightedContractAssignmentAdjuster(39926.0),
                        new TieredWeightedContractAssignmentAdjuster(
                                new ArrayList<>(List.of(3543.0, 7208.0, 7813.0)),
                                new ArrayList<>(List.of(1.14, 0.93, 1.08))),
                        new PercentWeightedContractAssignmentAdjuster(23.9),
                        new SourceWeightedContractAssignmentAdjuster(
                                new HashMap<>(Map.of("online", 0.8, "north", 0.73, "south", 1.1))))),
                new ArrayList<>(),
                3.7,
                59712.3);
    }
}
