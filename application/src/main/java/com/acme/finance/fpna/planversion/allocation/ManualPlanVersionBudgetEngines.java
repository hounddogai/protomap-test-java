package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionBudgetEngines {
    private ManualPlanVersionBudgetEngines() {}

    public static ManualPlanVersionBudgetEngine defaultManualPlanVersionBudgetEngine(Registry flags) {
        return new ManualPlanVersionBudgetEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualPlanVersionBudgetAdjuster(flags, "manual-plan-version-budget-strict", 4.2),
                        new MinimumManualPlanVersionBudgetAdjuster(38.0),
                        new TieredManualPlanVersionBudgetAdjuster(
                                new ArrayList<>(List.of(1469.0, 3477.0, 3606.0, 7033.0)),
                                new ArrayList<>(List.of(0.85, 0.88, 0.85, 0.97))),
                        new ManualPlanVersionBudgetCreatedAtOffsetAdjuster(0.76))),
                new ArrayList<>(),
                4.6,
                50808.0);
    }
}
