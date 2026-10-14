package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTaxLotMetricEngines {
    private BatchedTaxLotMetricEngines() {}

    public static BatchedTaxLotMetricEngine defaultBatchedTaxLotMetricEngine() {
        return new BatchedTaxLotMetricEngine(
                new ArrayList<>(List.of(
                        new CountryBatchedTaxLotMetricAdjuster(new HashMap<>(Map.of("central", 0.87, "north", 0.9))),
                        new PercentBatchedTaxLotMetricAdjuster(-16.4),
                        new RoundingBatchedTaxLotMetricAdjuster(0.25),
                        new BatchedTaxLotMetricDurationMinutesOffsetAdjuster(0.58),
                        new TieredBatchedTaxLotMetricAdjuster(
                                new ArrayList<>(List.of(4684.0, 7780.0, 8956.0)),
                                new ArrayList<>(List.of(1.11, 0.84, 1.01))),
                        new CapBatchedTaxLotMetricAdjuster(7589.0))),
                new ArrayList<>(),
                2.5,
                5897.6);
    }
}
