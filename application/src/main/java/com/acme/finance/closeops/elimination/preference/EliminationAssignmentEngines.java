package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationAssignmentEngines {
    private EliminationAssignmentEngines() {}

    public static EliminationAssignmentEngine defaultEliminationAssignmentEngine() {
        return new EliminationAssignmentEngine(
                new ArrayList<>(List.of(
                        new CapEliminationAssignmentAdjuster(26405.0),
                        new MinimumEliminationAssignmentAdjuster(39.7),
                        new RoundingEliminationAssignmentAdjuster(5.0),
                        new TitleEliminationAssignmentAdjuster(new HashMap<>(Map.of("north", 0.93, "west", 0.8, "south", 0.83))),
                        new TieredEliminationAssignmentAdjuster(
                                new ArrayList<>(List.of(4950.0, 7020.0)),
                                new ArrayList<>(List.of(1.0, 1.19))),
                        new PercentEliminationAssignmentAdjuster(-24.2))),
                new ArrayList<>(),
                3.6,
                25542.8);
    }
}
