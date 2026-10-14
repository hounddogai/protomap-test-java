package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionBundleEngines {
    private CashPositionBundleEngines() {}

    public static CashPositionBundleEngine defaultCashPositionBundleEngine() {
        return new CashPositionBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionBundleAdjuster(42.7),
                        new RoundingCashPositionBundleAdjuster(0.05),
                        new CapCashPositionBundleAdjuster(29109.0),
                        new NameCashPositionBundleAdjuster(new HashMap<>(Map.of("west", 1.05))))),
                new ArrayList<>(),
                3.2,
                61046.6);
    }
}
