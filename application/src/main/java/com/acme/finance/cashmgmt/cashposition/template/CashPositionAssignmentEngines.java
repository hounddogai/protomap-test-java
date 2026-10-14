package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionAssignmentEngines {
    private CashPositionAssignmentEngines() {}

    public static CashPositionAssignmentEngine defaultCashPositionAssignmentEngine() {
        return new CashPositionAssignmentEngine(
                new ArrayList<>(List.of(
                        new MinimumCashPositionAssignmentAdjuster(12.7),
                        new CapCashPositionAssignmentAdjuster(25998.0),
                        new PercentCashPositionAssignmentAdjuster(13.9),
                        new LocaleCashPositionAssignmentAdjuster(new HashMap<>(Map.of("online", 0.81, "east", 0.76))),
                        new TieredCashPositionAssignmentAdjuster(
                                new ArrayList<>(List.of(7083.0, 7766.0)),
                                new ArrayList<>(List.of(0.98, 1.17))),
                        new RoundingCashPositionAssignmentAdjuster(0.05))),
                new ArrayList<>(),
                3.2,
                66043.8);
    }
}
