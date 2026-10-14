package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractForecastEngines {
    private ContractForecastEngines() {}

    public static ContractForecastEngine defaultContractForecastEngine() {
        return new ContractForecastEngine(
                new ArrayList<>(List.of(
                        new CapContractForecastAdjuster(4890.0),
                        new TieredContractForecastAdjuster(
                                new ArrayList<>(List.of(1355.0, 4240.0, 8106.0, 9828.0)),
                                new ArrayList<>(List.of(0.9, 0.8, 0.93, 1.03))),
                        new RoundingContractForecastAdjuster(5.0))),
                new ArrayList<>(),
                2.9,
                4788.4);
    }
}
