package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionReservationEngines {
    private SubmissionReservationEngines() {}

    public static SubmissionReservationEngine defaultSubmissionReservationEngine() {
        return new SubmissionReservationEngine(
                new ArrayList<>(List.of(
                        new TieredSubmissionReservationAdjuster(
                                new ArrayList<>(List.of(4669.0, 8980.0, 9753.0)),
                                new ArrayList<>(List.of(1.18, 0.88, 0.96))),
                        new CategorySubmissionReservationAdjuster(new HashMap<>(Map.of("west", 1.17, "retail", 0.87))),
                        new RoundingSubmissionReservationAdjuster(1.0))),
                new ArrayList<>(),
                2.8,
                53196.2);
    }
}
