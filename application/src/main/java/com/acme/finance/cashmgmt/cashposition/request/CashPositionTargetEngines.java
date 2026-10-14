package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionTargetEngines {
    private CashPositionTargetEngines() {}

    public static CashPositionTargetEngine defaultCashPositionTargetEngine() {
        return new CashPositionTargetEngine(
                new ArrayList<>(List.of(
                        new CapCashPositionTargetAdjuster(20276.0),
                        new CashPositionTargetRevisionOffsetAdjuster(1.07),
                        new UnitCashPositionTargetAdjuster(new HashMap<>(Map.of("central", 0.77, "west", 1.17, "south", 1.08))),
                        new RoundingCashPositionTargetAdjuster(0.05),
                        new MinimumCashPositionTargetAdjuster(28.5))),
                new ArrayList<>(),
                3.3,
                27775.7);
    }
}
