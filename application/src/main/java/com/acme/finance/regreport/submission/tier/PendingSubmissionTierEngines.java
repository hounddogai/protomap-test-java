package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingSubmissionTierEngines {
    private PendingSubmissionTierEngines() {}

    public static PendingSubmissionTierEngine defaultPendingSubmissionTierEngine() {
        return new PendingSubmissionTierEngine(
                new ArrayList<>(List.of(
                        new PercentPendingSubmissionTierAdjuster(5.0),
                        new MinimumPendingSubmissionTierAdjuster(28.1),
                        new CapPendingSubmissionTierAdjuster(40911.0))),
                new ArrayList<>(),
                4.8,
                48167.0);
    }
}
