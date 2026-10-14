package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCapitalCallReviewEngines {
    private BatchedCapitalCallReviewEngines() {}

    public static BatchedCapitalCallReviewEngine defaultBatchedCapitalCallReviewEngine() {
        return new BatchedCapitalCallReviewEngine(
                new ArrayList<>(List.of(
                        new CategoryBatchedCapitalCallReviewAdjuster(new HashMap<>(Map.of("west", 1.17))),
                        new BatchedCapitalCallReviewPrincipalOffsetAdjuster(1.21),
                        new MinimumBatchedCapitalCallReviewAdjuster(30.9),
                        new RoundingBatchedCapitalCallReviewAdjuster(5.0),
                        new PercentBatchedCapitalCallReviewAdjuster(2.6))),
                new ArrayList<>(),
                4.0,
                37227.7);
    }
}
