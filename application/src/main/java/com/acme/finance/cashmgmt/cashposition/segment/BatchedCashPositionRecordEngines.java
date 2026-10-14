package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCashPositionRecordEngines {
    private BatchedCashPositionRecordEngines() {}

    public static BatchedCashPositionRecordEngine defaultBatchedCashPositionRecordEngine() {
        return new BatchedCashPositionRecordEngine(
                new ArrayList<>(List.of(
                        new CapBatchedCashPositionRecordAdjuster(24486.0),
                        new TieredBatchedCashPositionRecordAdjuster(
                                new ArrayList<>(List.of(1335.0, 2032.0, 3671.0, 9107.0)),
                                new ArrayList<>(List.of(0.81, 1.2, 1.0, 1.18))),
                        new RoundingBatchedCashPositionRecordAdjuster(0.5),
                        new TitleBatchedCashPositionRecordAdjuster(new HashMap<>(Map.of("online", 1.01, "south", 0.81))),
                        new PercentBatchedCashPositionRecordAdjuster(-3.3))),
                new ArrayList<>(),
                4.4,
                2526.5);
    }
}
