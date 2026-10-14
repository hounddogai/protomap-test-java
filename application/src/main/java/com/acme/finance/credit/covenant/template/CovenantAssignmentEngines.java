package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantAssignmentEngines {
    private CovenantAssignmentEngines() {}

    public static CovenantAssignmentEngine defaultCovenantAssignmentEngine() {
        return new CovenantAssignmentEngine(
                new ArrayList<>(List.of(
                        new LabelCovenantAssignmentAdjuster(new HashMap<>(Map.of("retail", 1.23))),
                        new TieredCovenantAssignmentAdjuster(
                                new ArrayList<>(List.of(2313.0, 3616.0, 5218.0)),
                                new ArrayList<>(List.of(1.08, 1.17, 1.11))),
                        new CapCovenantAssignmentAdjuster(5667.0),
                        new MinimumCovenantAssignmentAdjuster(4.4),
                        new PercentCovenantAssignmentAdjuster(-15.3))),
                new ArrayList<>(),
                1.4,
                95933.7);
    }
}
