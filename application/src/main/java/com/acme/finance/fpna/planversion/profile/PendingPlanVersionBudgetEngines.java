package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingPlanVersionBudgetEngines {
    private PendingPlanVersionBudgetEngines() {}

    public static PendingPlanVersionBudgetEngine defaultPendingPlanVersionBudgetEngine(Registry flags) {
        return new PendingPlanVersionBudgetEngine(
                new ArrayList<>(List.of(
                        new CapPendingPlanVersionBudgetAdjuster(43259.0),
                        new PercentPendingPlanVersionBudgetAdjuster(15.3),
                        new PendingPlanVersionBudgetWindowDaysOffsetAdjuster(1.1),
                        new FlaggedPendingPlanVersionBudgetAdjuster(flags, "pending-plan-version-budget-lenient", 4.7),
                        new MinimumPendingPlanVersionBudgetAdjuster(8.1),
                        new RoundingPendingPlanVersionBudgetAdjuster(0.25))),
                new ArrayList<>(),
                4.3,
                14548.4);
    }
}
