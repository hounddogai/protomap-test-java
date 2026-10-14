package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledExposureProposalEngines {
    private ScheduledExposureProposalEngines() {}

    public static ScheduledExposureProposalEngine defaultScheduledExposureProposalEngine() {
        return new ScheduledExposureProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledExposureProposalAdjuster(16.8),
                        new TieredScheduledExposureProposalAdjuster(
                                new ArrayList<>(List.of(3249.0, 4973.0, 6016.0, 6074.0)),
                                new ArrayList<>(List.of(0.86, 0.97, 0.81, 1.19))),
                        new PercentScheduledExposureProposalAdjuster(7.7))),
                new ArrayList<>(),
                1.1,
                51130.7);
    }
}
