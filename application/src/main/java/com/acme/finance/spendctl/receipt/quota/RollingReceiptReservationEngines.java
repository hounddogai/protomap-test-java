package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingReceiptReservationEngines {
    private RollingReceiptReservationEngines() {}

    public static RollingReceiptReservationEngine defaultRollingReceiptReservationEngine() {
        return new RollingReceiptReservationEngine(
                new ArrayList<>(List.of(
                        new TitleRollingReceiptReservationAdjuster(
                                new HashMap<>(Map.of("north", 1.34, "central", 0.95, "online", 1.2))),
                        new RollingReceiptReservationAmountOffsetAdjuster(1.02),
                        new CapRollingReceiptReservationAdjuster(40445.0),
                        new TieredRollingReceiptReservationAdjuster(
                                new ArrayList<>(List.of(5468.0, 6645.0, 9807.0)),
                                new ArrayList<>(List.of(1.09, 1.15, 0.81))))),
                new ArrayList<>(),
                5.0,
                93950.5);
    }
}
