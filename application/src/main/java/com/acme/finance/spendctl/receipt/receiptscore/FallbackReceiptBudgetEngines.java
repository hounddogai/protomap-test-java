package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReceiptBudgetEngines {
    private FallbackReceiptBudgetEngines() {}

    public static FallbackReceiptBudgetEngine defaultFallbackReceiptBudgetEngine() {
        return new FallbackReceiptBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackReceiptBudgetAdjuster(
                                new ArrayList<>(List.of(3691.0, 4531.0, 9293.0)),
                                new ArrayList<>(List.of(0.84, 1.03, 1.02))),
                        new FallbackReceiptBudgetLimitOffsetAdjuster(1.46),
                        new MinimumFallbackReceiptBudgetAdjuster(9.9),
                        new RoundingFallbackReceiptBudgetAdjuster(0.1))),
                new ArrayList<>(),
                4.6,
                52215.2);
    }
}
