package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionBudgetEngines {
    private PlanVersionBudgetEngines() {}

    public static PlanVersionBudgetEngine defaultPlanVersionBudgetEngine(Registry flags) {
        return new PlanVersionBudgetEngine(
                new ArrayList<>(List.of(
                        new PlanVersionBudgetValueDateOffsetAdjuster(1.14),
                        new CapPlanVersionBudgetAdjuster(2138.0),
                        new PercentPlanVersionBudgetAdjuster(20.2),
                        new NamePlanVersionBudgetAdjuster(new HashMap<>(Map.of("retail", 1.31, "central", 1.25))),
                        new TieredPlanVersionBudgetAdjuster(
                                new ArrayList<>(List.of(4016.0, 7298.0, 9527.0)),
                                new ArrayList<>(List.of(0.9, 0.88, 0.83))),
                        new FlaggedPlanVersionBudgetAdjuster(flags, "plan-version-budget-tiered", -8.1))),
                new ArrayList<>(),
                0.1,
                42139.5);
    }
}
