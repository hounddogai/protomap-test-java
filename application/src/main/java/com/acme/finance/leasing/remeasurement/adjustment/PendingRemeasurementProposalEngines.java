package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class PendingRemeasurementProposalEngines {
    private PendingRemeasurementProposalEngines() {}

    public static PendingRemeasurementProposalEngine defaultPendingRemeasurementProposalEngine() {
        return new PendingRemeasurementProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingRemeasurementProposalAdjuster(0.5),
                        new PendingRemeasurementProposalCreatedAtOffsetAdjuster(1.27),
                        new CapPendingRemeasurementProposalAdjuster(36060.0),
                        new PercentPendingRemeasurementProposalAdjuster(-17.8),
                        new MinimumPendingRemeasurementProposalAdjuster(47.7))),
                new ArrayList<>(),
                0.6,
                26026.8);
    }
}
