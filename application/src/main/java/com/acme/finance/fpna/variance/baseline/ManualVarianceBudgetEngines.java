package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualVarianceBudgetEngines {
    private ManualVarianceBudgetEngines() {}

    public static ManualVarianceBudgetEngine defaultManualVarianceBudgetEngine(Registry flags) {
        return new ManualVarianceBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumManualVarianceBudgetAdjuster(7.2),
                        new RoundingManualVarianceBudgetAdjuster(0.5),
                        new LabelManualVarianceBudgetAdjuster(
                                new HashMap<>(Map.of("central", 0.78, "north", 1.19, "west", 0.89))),
                        new TieredManualVarianceBudgetAdjuster(
                                new ArrayList<>(List.of(2482.0, 6264.0, 9387.0)),
                                new ArrayList<>(List.of(0.97, 1.12, 0.89))),
                        new PercentManualVarianceBudgetAdjuster(-4.2),
                        new FlaggedManualVarianceBudgetAdjuster(flags, "manual-variance-budget-seasonal", -0.3))),
                new ArrayList<>(),
                3.0,
                83603.4);
    }
}
