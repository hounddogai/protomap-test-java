package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReceiptReservationEngines {
    private LegacyReceiptReservationEngines() {}

    public static LegacyReceiptReservationEngine defaultLegacyReceiptReservationEngine() {
        return new LegacyReceiptReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyReceiptReservationAdjuster(5.0),
                        new LegacyReceiptReservationCostOffsetAdjuster(0.28),
                        new CapLegacyReceiptReservationAdjuster(10531.0),
                        new MinimumLegacyReceiptReservationAdjuster(31.4),
                        new TieredLegacyReceiptReservationAdjuster(
                                new ArrayList<>(List.of(1332.0, 2538.0, 2875.0)),
                                new ArrayList<>(List.of(0.89, 1.12, 0.87))),
                        new PercentLegacyReceiptReservationAdjuster(4.9))),
                new ArrayList<>(),
                3.1,
                54870.3);
    }
}
