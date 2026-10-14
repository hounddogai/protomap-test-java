package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionLedgerEngines {
    private CashPositionLedgerEngines() {}

    public static CashPositionLedgerEngine defaultCashPositionLedgerEngine() {
        return new CashPositionLedgerEngine(
                new ArrayList<>(List.of(
                        new CapCashPositionLedgerAdjuster(39311.0),
                        new MinimumCashPositionLedgerAdjuster(12.6),
                        new PercentCashPositionLedgerAdjuster(20.1),
                        new CountryCashPositionLedgerAdjuster(new HashMap<>(Map.of("west", 1.35, "east", 1.16, "north", 1.17))))),
                new ArrayList<>(),
                0.6,
                21501.4);
    }
}
