package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictValidationBudgetEngines {
    private StrictValidationBudgetEngines() {}

    public static StrictValidationBudgetEngine defaultStrictValidationBudgetEngine() {
        return new StrictValidationBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictValidationBudgetAdjuster(15.7),
                        new RoundingStrictValidationBudgetAdjuster(5.0),
                        new TieredStrictValidationBudgetAdjuster(
                                new ArrayList<>(List.of(5780.0, 6635.0, 8603.0)),
                                new ArrayList<>(List.of(0.96, 1.03, 0.91))),
                        new NameStrictValidationBudgetAdjuster(new HashMap<>(Map.of("west", 1.21, "north", 1.28))),
                        new PercentStrictValidationBudgetAdjuster(23.7),
                        new StrictValidationBudgetLimitOffsetAdjuster(0.74))),
                new ArrayList<>(),
                4.9,
                20392.5);
    }
}
