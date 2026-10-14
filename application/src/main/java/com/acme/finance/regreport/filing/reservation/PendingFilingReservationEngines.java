package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingFilingReservationEngines {
    private PendingFilingReservationEngines() {}

    public static PendingFilingReservationEngine defaultPendingFilingReservationEngine(Registry flags) {
        return new PendingFilingReservationEngine(
                new ArrayList<>(List.of(
                        new PendingFilingReservationDiscountOffsetAdjuster(1.58),
                        new RoundingPendingFilingReservationAdjuster(0.5),
                        new FlaggedPendingFilingReservationAdjuster(flags, "pending-filing-reservation-legacy", -9.8),
                        new CapPendingFilingReservationAdjuster(22894.0))),
                new ArrayList<>(),
                2.0,
                31880.4);
    }
}
