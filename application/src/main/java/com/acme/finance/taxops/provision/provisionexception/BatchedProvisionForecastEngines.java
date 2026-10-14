package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class BatchedProvisionForecastEngines {
    private BatchedProvisionForecastEngines() {}

    public static BatchedProvisionForecastEngine defaultBatchedProvisionForecastEngine() {
        return new BatchedProvisionForecastEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedProvisionForecastAdjuster(
                                new ArrayList<>(List.of(3502.0, 6659.0, 6815.0, 7948.0)),
                                new ArrayList<>(List.of(1.14, 1.0, 1.1, 1.19))),
                        new RoundingBatchedProvisionForecastAdjuster(0.05),
                        new BatchedProvisionForecastMarginOffsetAdjuster(0.22))),
                new ArrayList<>(),
                4.2,
                33745.9);
    }
}
