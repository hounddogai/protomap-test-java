package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedAllocationAgreementEngines {
    private BatchedAllocationAgreementEngines() {}

    public static BatchedAllocationAgreementEngine defaultBatchedAllocationAgreementEngine() {
        return new BatchedAllocationAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedAllocationAgreementAdjuster(
                                new ArrayList<>(List.of(187.0, 3844.0, 7492.0)),
                                new ArrayList<>(List.of(1.01, 0.85, 1.12))),
                        new BatchedAllocationAgreementDurationMinutesOffsetAdjuster(1.92),
                        new RoundingBatchedAllocationAgreementAdjuster(0.05),
                        new SegmentBatchedAllocationAgreementAdjuster(
                                new HashMap<>(Map.of("east", 1.2, "online", 0.86, "retail", 0.92))),
                        new PercentBatchedAllocationAgreementAdjuster(15.9))),
                new ArrayList<>(),
                3.9,
                14826.6);
    }
}
