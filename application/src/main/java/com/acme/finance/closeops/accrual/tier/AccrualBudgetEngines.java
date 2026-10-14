package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualBudgetEngines {
    private AccrualBudgetEngines() {}

    public static AccrualBudgetEngine defaultAccrualBudgetEngine(Registry flags) {
        return new AccrualBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentAccrualBudgetAdjuster(-8.4),
                        new FlaggedAccrualBudgetAdjuster(flags, "accrual-budget-seasonal", 7.1),
                        new LabelAccrualBudgetAdjuster(new HashMap<>(Map.of("central", 1.2, "south", 0.8))))),
                new ArrayList<>(),
                1.2,
                93843.0);
    }
}
