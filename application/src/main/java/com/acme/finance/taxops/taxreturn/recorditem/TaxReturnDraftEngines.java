package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnDraftEngines {
    private TaxReturnDraftEngines() {}

    public static TaxReturnDraftEngine defaultTaxReturnDraftEngine() {
        return new TaxReturnDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxReturnDraftAdjuster(10.8),
                        new TaxReturnDraftDiscountOffsetAdjuster(0.47),
                        new TieredTaxReturnDraftAdjuster(
                                new ArrayList<>(List.of(2350.0, 9943.0)),
                                new ArrayList<>(List.of(0.86, 0.92))))),
                new ArrayList<>(),
                3.6,
                17413.6);
    }
}
