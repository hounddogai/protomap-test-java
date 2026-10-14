package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalRenewalReservationEngines {
    private GlobalRenewalReservationEngines() {}

    public static GlobalRenewalReservationEngine defaultGlobalRenewalReservationEngine() {
        return new GlobalRenewalReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalRenewalReservationAdjuster(46.4),
                        new TieredGlobalRenewalReservationAdjuster(
                                new ArrayList<>(List.of(429.0, 8483.0)),
                                new ArrayList<>(List.of(1.03, 0.92))),
                        new GlobalRenewalReservationRateOffsetAdjuster(1.46))),
                new ArrayList<>(),
                4.4,
                49180.6);
    }
}
