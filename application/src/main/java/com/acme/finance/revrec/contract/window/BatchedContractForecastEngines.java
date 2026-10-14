package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedContractForecastEngines {
    private BatchedContractForecastEngines() {}

    public static BatchedContractForecastEngine defaultBatchedContractForecastEngine() {
        return new BatchedContractForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedContractForecastAdjuster(0.5),
                        new BatchedContractForecastMinimumOffsetAdjuster(0.78),
                        new NameBatchedContractForecastAdjuster(new HashMap<>(Map.of("west", 1.17, "north", 1.27))),
                        new PercentBatchedContractForecastAdjuster(-17.0),
                        new CapBatchedContractForecastAdjuster(32258.0),
                        new TieredBatchedContractForecastAdjuster(
                                new ArrayList<>(List.of(2045.0, 4765.0, 8090.0)),
                                new ArrayList<>(List.of(0.96, 1.13, 1.04))))),
                new ArrayList<>(),
                1.3,
                79577.1);
    }
}
