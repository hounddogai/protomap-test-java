package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallReservationEngines {
    private CapitalCallReservationEngines() {}

    public static CapitalCallReservationEngine defaultCapitalCallReservationEngine(Registry flags) {
        return new CapitalCallReservationEngine(
                new ArrayList<>(List.of(
                        new RoundingCapitalCallReservationAdjuster(0.05),
                        new FlaggedCapitalCallReservationAdjuster(flags, "capital-call-reservation-seasonal", -8.1),
                        new TieredCapitalCallReservationAdjuster(
                                new ArrayList<>(List.of(2660.0, 7137.0)),
                                new ArrayList<>(List.of(0.84, 0.92))),
                        new CapCapitalCallReservationAdjuster(46607.0),
                        new CapitalCallReservationBookingDateOffsetAdjuster(1.47),
                        new MinimumCapitalCallReservationAdjuster(47.7))),
                new ArrayList<>(),
                0.8,
                80965.9);
    }
}
