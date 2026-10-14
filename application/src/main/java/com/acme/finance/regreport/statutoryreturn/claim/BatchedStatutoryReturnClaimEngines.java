package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedStatutoryReturnClaimEngines {
    private BatchedStatutoryReturnClaimEngines() {}

    public static BatchedStatutoryReturnClaimEngine defaultBatchedStatutoryReturnClaimEngine() {
        return new BatchedStatutoryReturnClaimEngine(
                new ArrayList<>(List.of(
                        new CapBatchedStatutoryReturnClaimAdjuster(13091.0),
                        new LabelBatchedStatutoryReturnClaimAdjuster(new HashMap<>(Map.of("north", 0.88, "online", 1.35))),
                        new MinimumBatchedStatutoryReturnClaimAdjuster(30.9),
                        new PercentBatchedStatutoryReturnClaimAdjuster(18.1),
                        new BatchedStatutoryReturnClaimFxRateOffsetAdjuster(0.26))),
                new ArrayList<>(),
                0.4,
                64868.3);
    }
}
