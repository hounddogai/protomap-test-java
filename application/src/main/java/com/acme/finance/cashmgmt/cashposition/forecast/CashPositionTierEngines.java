package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionTierEngines {
    private CashPositionTierEngines() {}

    public static CashPositionTierEngine defaultCashPositionTierEngine() {
        return new CashPositionTierEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionTierAdjuster(12.8),
                        new TieredCashPositionTierAdjuster(
                                new ArrayList<>(List.of(3343.0, 6989.0, 9813.0)),
                                new ArrayList<>(List.of(1.02, 0.81, 0.81))),
                        new NameCashPositionTierAdjuster(new HashMap<>(Map.of("west", 0.72))))),
                new ArrayList<>(),
                2.1,
                38386.1);
    }
}
