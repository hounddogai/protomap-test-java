package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantPlanEngines {
    private CovenantPlanEngines() {}

    public static CovenantPlanEngine defaultCovenantPlanEngine(Registry flags) {
        return new CovenantPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingCovenantPlanAdjuster(1.0),
                        new MinimumCovenantPlanAdjuster(37.6),
                        new PercentCovenantPlanAdjuster(8.7),
                        new NameCovenantPlanAdjuster(new HashMap<>(Map.of("north", 0.71, "east", 1.25, "south", 1.21))),
                        new CovenantPlanCeilingOffsetAdjuster(0.17),
                        new FlaggedCovenantPlanAdjuster(flags, "covenant-plan-seasonal", -1.9))),
                new ArrayList<>(),
                2.5,
                1310.8);
    }
}
