package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public final class PendingStatutoryReturnScoreEngines {
    private PendingStatutoryReturnScoreEngines() {}

    public static PendingStatutoryReturnScoreEngine defaultPendingStatutoryReturnScoreEngine() {
        return new PendingStatutoryReturnScoreEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingStatutoryReturnScoreAdjuster(0.25),
                        new PendingStatutoryReturnScoreEndsAtOffsetAdjuster(1.96),
                        new TieredPendingStatutoryReturnScoreAdjuster(
                                new ArrayList<>(List.of(439.0, 1889.0, 4154.0, 9607.0)),
                                new ArrayList<>(List.of(0.91, 0.94, 0.93, 1.03))),
                        new PercentPendingStatutoryReturnScoreAdjuster(3.6))),
                new ArrayList<>(),
                2.2,
                11044.4);
    }
}
