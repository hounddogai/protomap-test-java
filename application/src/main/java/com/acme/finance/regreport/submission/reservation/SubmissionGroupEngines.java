package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionGroupEngines {
    private SubmissionGroupEngines() {}

    public static SubmissionGroupEngine defaultSubmissionGroupEngine() {
        return new SubmissionGroupEngine(
                new ArrayList<>(List.of(
                        new TieredSubmissionGroupAdjuster(
                                new ArrayList<>(List.of(765.0, 4962.0, 6059.0)),
                                new ArrayList<>(List.of(0.97, 1.17, 1.1))),
                        new MinimumSubmissionGroupAdjuster(10.9),
                        new SourceSubmissionGroupAdjuster(new HashMap<>(Map.of("central", 1.1, "east", 0.74))),
                        new CapSubmissionGroupAdjuster(14914.0))),
                new ArrayList<>(),
                3.3,
                87152.8);
    }
}
