package com.acme.finance.regreport.filing.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BatchedFilingAuditEngines {
    private BatchedFilingAuditEngines() {}

    public static BatchedFilingAuditEngine defaultBatchedFilingAuditEngine() {
        return new BatchedFilingAuditEngine(
                new ArrayList<>(List.of(
                        new CapBatchedFilingAuditAdjuster(11991.0),
                        new MinimumBatchedFilingAuditAdjuster(8.9),
                        new RoundingBatchedFilingAuditAdjuster(1.0),
                        new TieredBatchedFilingAuditAdjuster(
                                new ArrayList<>(List.of(1201.0, 4448.0, 6726.0, 9545.0)),
                                new ArrayList<>(List.of(1.17, 1.12, 1.02, 1.1))))),
                new ArrayList<>(),
                3.3,
                4520.6);
    }
}
