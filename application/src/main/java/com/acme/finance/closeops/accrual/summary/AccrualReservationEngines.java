package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public final class AccrualReservationEngines {
    private AccrualReservationEngines() {}

    public static AccrualReservationEngine defaultAccrualReservationEngine() {
        return new AccrualReservationEngine(
                new ArrayList<>(List.of(
                        new PercentAccrualReservationAdjuster(-20.7),
                        new MinimumAccrualReservationAdjuster(43.1),
                        new AccrualReservationTaxRateOffsetAdjuster(0.9))),
                new ArrayList<>(),
                1.6,
                76185.7);
    }
}
