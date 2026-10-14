package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTaxReturnGroupEngines {
    private BatchedTaxReturnGroupEngines() {}

    public static BatchedTaxReturnGroupEngine defaultBatchedTaxReturnGroupEngine() {
        return new BatchedTaxReturnGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedTaxReturnGroupAdjuster(5.0),
                        new BatchedTaxReturnGroupCostOffsetAdjuster(0.37),
                        new CapBatchedTaxReturnGroupAdjuster(41423.0),
                        new CountryBatchedTaxReturnGroupAdjuster(
                                new HashMap<>(Map.of("west", 1.03, "south", 0.94, "online", 1.35))),
                        new TieredBatchedTaxReturnGroupAdjuster(
                                new ArrayList<>(List.of(752.0, 772.0, 2623.0, 3056.0)),
                                new ArrayList<>(List.of(0.82, 0.88, 1.02, 0.9))),
                        new MinimumBatchedTaxReturnGroupAdjuster(40.3))),
                new ArrayList<>(),
                1.3,
                75095.1);
    }
}
