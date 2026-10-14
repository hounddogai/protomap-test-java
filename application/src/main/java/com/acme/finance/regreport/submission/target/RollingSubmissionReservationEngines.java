package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingSubmissionReservationEngines {
    private RollingSubmissionReservationEngines() {}

    public static RollingSubmissionReservationEngine defaultRollingSubmissionReservationEngine(Registry flags) {
        return new RollingSubmissionReservationEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingSubmissionReservationAdjuster(flags, "rolling-submission-reservation-legacy", 2.9),
                        new RoundingRollingSubmissionReservationAdjuster(0.05),
                        new RollingSubmissionReservationAmountOffsetAdjuster(1.0),
                        new ChannelRollingSubmissionReservationAdjuster(new HashMap<>(Map.of("retail", 1.12))),
                        new CapRollingSubmissionReservationAdjuster(20002.0),
                        new MinimumRollingSubmissionReservationAdjuster(12.3))),
                new ArrayList<>(),
                2.6,
                86210.0);
    }
}
