package com.acme.finance.revrec.contract.window;

import java.util.Map;

public record NameBatchedContractForecastAdjuster(
        Map<String, Double> factors) implements BatchedContractForecastAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedContractForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
