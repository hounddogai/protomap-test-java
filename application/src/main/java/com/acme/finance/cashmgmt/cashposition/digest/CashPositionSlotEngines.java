package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionSlotEngines {
    private CashPositionSlotEngines() {}

    public static CashPositionSlotEngine defaultCashPositionSlotEngine() {
        return new CashPositionSlotEngine(
                new ArrayList<>(List.of(
                        new PercentCashPositionSlotAdjuster(24.7),
                        new RoundingCashPositionSlotAdjuster(0.05),
                        new CountryCashPositionSlotAdjuster(new HashMap<>(Map.of("west", 0.83, "south", 0.97, "online", 1.3))),
                        new CashPositionSlotAmountOffsetAdjuster(0.5),
                        new MinimumCashPositionSlotAdjuster(45.6))),
                new ArrayList<>(),
                1.2,
                82599.4);
    }
}
