package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalReceiptReservationEngines {
    private GlobalReceiptReservationEngines() {}

    public static GlobalReceiptReservationEngine defaultGlobalReceiptReservationEngine() {
        return new GlobalReceiptReservationEngine(
                new ArrayList<>(List.of(
                        new LabelGlobalReceiptReservationAdjuster(new HashMap<>(Map.of("south", 0.82))),
                        new CapGlobalReceiptReservationAdjuster(1102.0),
                        new TieredGlobalReceiptReservationAdjuster(
                                new ArrayList<>(List.of(6075.0, 6737.0, 8512.0)),
                                new ArrayList<>(List.of(1.09, 0.82, 0.86))),
                        new GlobalReceiptReservationInterestRateOffsetAdjuster(1.94))),
                new ArrayList<>(),
                3.0,
                20288.6);
    }
}
