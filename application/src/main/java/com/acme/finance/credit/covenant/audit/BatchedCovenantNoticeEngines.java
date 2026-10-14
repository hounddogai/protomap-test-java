package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCovenantNoticeEngines {
    private BatchedCovenantNoticeEngines() {}

    public static BatchedCovenantNoticeEngine defaultBatchedCovenantNoticeEngine() {
        return new BatchedCovenantNoticeEngine(
                new ArrayList<>(List.of(
                        new SegmentBatchedCovenantNoticeAdjuster(new HashMap<>(Map.of("west", 1.21))),
                        new BatchedCovenantNoticeRateOffsetAdjuster(1.86),
                        new MinimumBatchedCovenantNoticeAdjuster(16.5),
                        new CapBatchedCovenantNoticeAdjuster(1087.0),
                        new PercentBatchedCovenantNoticeAdjuster(-2.5),
                        new RoundingBatchedCovenantNoticeAdjuster(1.0))),
                new ArrayList<>(),
                4.2,
                34073.2);
    }
}
