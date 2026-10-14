package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSubmissionCycleEngines {
    private GlobalSubmissionCycleEngines() {}

    public static GlobalSubmissionCycleEngine defaultGlobalSubmissionCycleEngine() {
        return new GlobalSubmissionCycleEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalSubmissionCycleAdjuster(-3.0),
                        new CapGlobalSubmissionCycleAdjuster(17241.0),
                        new RoundingGlobalSubmissionCycleAdjuster(0.25),
                        new TieredGlobalSubmissionCycleAdjuster(
                                new ArrayList<>(List.of(186.0, 569.0, 1353.0, 2670.0)),
                                new ArrayList<>(List.of(0.82, 1.1, 1.09, 1.11))))),
                new ArrayList<>(),
                0.8,
                14399.0);
    }
}
