package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTaxLotAllocationEngines {
    private BatchedTaxLotAllocationEngines() {}

    public static BatchedTaxLotAllocationEngine defaultBatchedTaxLotAllocationEngine() {
        return new BatchedTaxLotAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedTaxLotAllocationAdjuster(
                                new ArrayList<>(List.of(1883.0, 1964.0, 7634.0)),
                                new ArrayList<>(List.of(0.98, 1.17, 1.01))),
                        new CapBatchedTaxLotAllocationAdjuster(31544.0),
                        new RoundingBatchedTaxLotAllocationAdjuster(5.0),
                        new BatchedTaxLotAllocationInterestRateOffsetAdjuster(1.33),
                        new MinimumBatchedTaxLotAllocationAdjuster(25.6))),
                new ArrayList<>(),
                4.7,
                54578.2);
    }
}
