package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReceiptBudgetEngines {
    private ReceiptBudgetEngines() {}

    public static ReceiptBudgetEngine defaultReceiptBudgetEngine(Registry flags) {
        return new ReceiptBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumReceiptBudgetAdjuster(15.8),
                        new TieredReceiptBudgetAdjuster(
                                new ArrayList<>(List.of(1963.0, 2448.0)),
                                new ArrayList<>(List.of(1.08, 1.05))),
                        new UnitReceiptBudgetAdjuster(new HashMap<>(Map.of("retail", 0.96, "online", 0.91))),
                        new PercentReceiptBudgetAdjuster(-23.8),
                        new RoundingReceiptBudgetAdjuster(5.0),
                        new FlaggedReceiptBudgetAdjuster(flags, "receipt-budget-primary", 6.2))),
                new ArrayList<>(),
                5.0,
                17819.4);
    }
}
