package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionDraftEngines {
    private CashPositionDraftEngines() {}

    public static CashPositionDraftEngine defaultCashPositionDraftEngine() {
        return new CashPositionDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionDraftAdjuster(6.6),
                        new CapCashPositionDraftAdjuster(2769.0),
                        new PercentCashPositionDraftAdjuster(6.9),
                        new RoundingCashPositionDraftAdjuster(1.0),
                        new CashPositionDraftTaxRateOffsetAdjuster(1.78))),
                new ArrayList<>(),
                2.8,
                97980.5);
    }
}
