package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSubmissionCycleEngines {
    private WeightedSubmissionCycleEngines() {}

    public static WeightedSubmissionCycleEngine defaultWeightedSubmissionCycleEngine() {
        return new WeightedSubmissionCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedSubmissionCycleAdjuster(1.0),
                        new PercentWeightedSubmissionCycleAdjuster(2.5),
                        new CapWeightedSubmissionCycleAdjuster(9349.0))),
                new ArrayList<>(),
                3.5,
                12704.3);
    }
}
