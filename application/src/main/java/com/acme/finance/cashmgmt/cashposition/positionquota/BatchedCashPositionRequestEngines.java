package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCashPositionRequestEngines {
    private BatchedCashPositionRequestEngines() {}

    public static BatchedCashPositionRequestEngine defaultBatchedCashPositionRequestEngine(Registry flags) {
        return new BatchedCashPositionRequestEngine(
                new ArrayList<>(List.of(
                        new BatchedCashPositionRequestVersionOffsetAdjuster(0.86),
                        new TieredBatchedCashPositionRequestAdjuster(
                                new ArrayList<>(List.of(3928.0, 7022.0, 7724.0)),
                                new ArrayList<>(List.of(0.87, 1.11, 1.04))),
                        new FlaggedBatchedCashPositionRequestAdjuster(flags, "batched-cash-position-request-strict", 7.8),
                        new NameBatchedCashPositionRequestAdjuster(new HashMap<>(Map.of("west", 0.76))),
                        new MinimumBatchedCashPositionRequestAdjuster(22.4))),
                new ArrayList<>(),
                1.0,
                33581.6);
    }
}
