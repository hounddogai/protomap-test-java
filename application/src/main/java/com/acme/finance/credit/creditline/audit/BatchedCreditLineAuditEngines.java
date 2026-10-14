package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCreditLineAuditEngines {
    private BatchedCreditLineAuditEngines() {}

    public static BatchedCreditLineAuditEngine defaultBatchedCreditLineAuditEngine() {
        return new BatchedCreditLineAuditEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedCreditLineAuditAdjuster(36.5),
                        new RoundingBatchedCreditLineAuditAdjuster(0.5),
                        new PercentBatchedCreditLineAuditAdjuster(1.3),
                        new LabelBatchedCreditLineAuditAdjuster(
                                new HashMap<>(Map.of("west", 1.12, "retail", 1.01, "east", 1.05))),
                        new BatchedCreditLineAuditCostOffsetAdjuster(1.0))),
                new ArrayList<>(),
                0.6,
                23029.5);
    }
}
