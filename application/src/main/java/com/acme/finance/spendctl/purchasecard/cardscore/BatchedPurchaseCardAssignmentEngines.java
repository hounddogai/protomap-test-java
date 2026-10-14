package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedPurchaseCardAssignmentEngines {
    private BatchedPurchaseCardAssignmentEngines() {}

    public static BatchedPurchaseCardAssignmentEngine defaultBatchedPurchaseCardAssignmentEngine() {
        return new BatchedPurchaseCardAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedPurchaseCardAssignmentAdjuster(11.8),
                        new TitleBatchedPurchaseCardAssignmentAdjuster(new HashMap<>(Map.of("north", 1.21))),
                        new MinimumBatchedPurchaseCardAssignmentAdjuster(43.5),
                        new TieredBatchedPurchaseCardAssignmentAdjuster(
                                new ArrayList<>(List.of(4692.0, 5570.0, 8746.0, 8866.0)),
                                new ArrayList<>(List.of(0.98, 0.95, 0.9, 0.96))),
                        new RoundingBatchedPurchaseCardAssignmentAdjuster(0.5))),
                new ArrayList<>(),
                3.7,
                99964.6);
    }
}
