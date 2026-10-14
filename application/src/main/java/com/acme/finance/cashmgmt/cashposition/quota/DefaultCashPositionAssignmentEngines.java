package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCashPositionAssignmentEngines {
    private DefaultCashPositionAssignmentEngines() {}

    public static DefaultCashPositionAssignmentEngine defaultDefaultCashPositionAssignmentEngine() {
        return new DefaultCashPositionAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultCashPositionAssignmentAdjuster(-13.0),
                        new RoundingDefaultCashPositionAssignmentAdjuster(0.1),
                        new CapDefaultCashPositionAssignmentAdjuster(4383.0),
                        new MinimumDefaultCashPositionAssignmentAdjuster(4.1))),
                new ArrayList<>(),
                1.7,
                58460.5);
    }
}
