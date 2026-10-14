package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnReservationEngines {
    private StatutoryReturnReservationEngines() {}

    public static StatutoryReturnReservationEngine defaultStatutoryReturnReservationEngine(Registry flags) {
        return new StatutoryReturnReservationEngine(
                new ArrayList<>(List.of(
                        new PercentStatutoryReturnReservationAdjuster(-24.7),
                        new FlaggedStatutoryReturnReservationAdjuster(flags, "statutory-return-reservation-manual", -9.1),
                        new MinimumStatutoryReturnReservationAdjuster(27.6),
                        new CapStatutoryReturnReservationAdjuster(47691.0))),
                new ArrayList<>(),
                1.3,
                14344.3);
    }
}
