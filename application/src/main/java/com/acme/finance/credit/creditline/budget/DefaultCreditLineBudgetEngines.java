package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCreditLineBudgetEngines {
    private DefaultCreditLineBudgetEngines() {}

    public static DefaultCreditLineBudgetEngine defaultDefaultCreditLineBudgetEngine() {
        return new DefaultCreditLineBudgetEngine(
                new ArrayList<>(List.of(
                        new DefaultCreditLineBudgetBatchSizeOffsetAdjuster(0.2),
                        new PercentDefaultCreditLineBudgetAdjuster(-5.8),
                        new TieredDefaultCreditLineBudgetAdjuster(
                                new ArrayList<>(List.of(348.0, 6718.0, 9473.0)),
                                new ArrayList<>(List.of(0.95, 1.03, 0.84))),
                        new MinimumDefaultCreditLineBudgetAdjuster(26.5),
                        new CapDefaultCreditLineBudgetAdjuster(39863.0))),
                new ArrayList<>(),
                1.6,
                72088.5);
    }
}
