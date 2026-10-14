package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotBudgetEngines {
    private TaxLotBudgetEngines() {}

    public static TaxLotBudgetEngine defaultTaxLotBudgetEngine() {
        return new TaxLotBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxLotBudgetAdjuster(41.9),
                        new RoundingTaxLotBudgetAdjuster(0.1),
                        new TieredTaxLotBudgetAdjuster(
                                new ArrayList<>(List.of(4158.0, 6092.0, 9470.0)),
                                new ArrayList<>(List.of(0.99, 1.01, 0.95))),
                        new PercentTaxLotBudgetAdjuster(-13.5))),
                new ArrayList<>(),
                2.1,
                42376.6);
    }
}
