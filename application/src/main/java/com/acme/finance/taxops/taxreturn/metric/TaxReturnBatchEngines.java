package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnBatchEngines {
    private TaxReturnBatchEngines() {}

    public static TaxReturnBatchEngine defaultTaxReturnBatchEngine() {
        return new TaxReturnBatchEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnBatchAdjuster(8.6),
                        new TieredTaxReturnBatchAdjuster(
                                new ArrayList<>(List.of(3974.0, 8288.0)),
                                new ArrayList<>(List.of(1.06, 0.82))),
                        new TaxReturnBatchAmountOffsetAdjuster(1.47),
                        new MinimumTaxReturnBatchAdjuster(12.2),
                        new CapTaxReturnBatchAdjuster(34676.0))),
                new ArrayList<>(),
                3.2,
                44969.7);
    }
}
