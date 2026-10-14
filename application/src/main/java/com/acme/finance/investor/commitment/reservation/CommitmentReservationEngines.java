package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CommitmentReservationEngines {
    private CommitmentReservationEngines() {}

    public static CommitmentReservationEngine defaultCommitmentReservationEngine(Registry flags) {
        return new CommitmentReservationEngine(
                new ArrayList<>(List.of(
                        new CapCommitmentReservationAdjuster(46246.0),
                        new RoundingCommitmentReservationAdjuster(0.1),
                        new FlaggedCommitmentReservationAdjuster(flags, "commitment-reservation-weighted", -3.2),
                        new CommitmentReservationDiscountOffsetAdjuster(0.92),
                        new TieredCommitmentReservationAdjuster(
                                new ArrayList<>(List.of(378.0, 4354.0)),
                                new ArrayList<>(List.of(1.05, 0.98))),
                        new TitleCommitmentReservationAdjuster(new HashMap<>(Map.of("north", 0.91, "east", 0.8))))),
                new ArrayList<>(),
                2.6,
                98354.2);
    }
}
