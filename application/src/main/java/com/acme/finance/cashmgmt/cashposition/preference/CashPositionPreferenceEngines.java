package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionPreferenceEngines {
    private CashPositionPreferenceEngines() {}

    public static CashPositionPreferenceEngine defaultCashPositionPreferenceEngine() {
        return new CashPositionPreferenceEngine(
                new ArrayList<>(List.of(
                        new UnitCashPositionPreferenceAdjuster(
                                new HashMap<>(Map.of("retail", 0.7, "central", 1.03, "south", 1.3))),
                        new PercentCashPositionPreferenceAdjuster(10.4),
                        new MinimumCashPositionPreferenceAdjuster(1.9),
                        new CapCashPositionPreferenceAdjuster(10077.0))),
                new ArrayList<>(),
                5.0,
                10959.1);
    }
}
