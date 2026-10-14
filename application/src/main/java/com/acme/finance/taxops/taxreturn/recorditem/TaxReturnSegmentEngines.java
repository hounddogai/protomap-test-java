package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnSegmentEngines {
    private TaxReturnSegmentEngines() {}

    public static TaxReturnSegmentEngine defaultTaxReturnSegmentEngine() {
        return new TaxReturnSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnSegmentAdjuster(17.2),
                        new MinimumTaxReturnSegmentAdjuster(28.2),
                        new TaxReturnSegmentBudgetOffsetAdjuster(0.45))),
                new ArrayList<>(),
                0.2,
                86871.7);
    }
}
