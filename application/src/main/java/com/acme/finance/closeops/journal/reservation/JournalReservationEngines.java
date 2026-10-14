package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class JournalReservationEngines {
    private JournalReservationEngines() {}

    public static JournalReservationEngine defaultJournalReservationEngine(Registry flags) {
        return new JournalReservationEngine(
                new ArrayList<>(List.of(
                        new CapJournalReservationAdjuster(5553.0),
                        new TieredJournalReservationAdjuster(
                                new ArrayList<>(List.of(3306.0, 3717.0, 7635.0, 8036.0)),
                                new ArrayList<>(List.of(0.91, 0.93, 1.1, 0.95))),
                        new JournalReservationMarginOffsetAdjuster(0.85),
                        new FlaggedJournalReservationAdjuster(flags, "journal-reservation-default", 1.4),
                        new RoundingJournalReservationAdjuster(0.25),
                        new PercentJournalReservationAdjuster(23.6))),
                new ArrayList<>(),
                4.7,
                30769.3);
    }
}
