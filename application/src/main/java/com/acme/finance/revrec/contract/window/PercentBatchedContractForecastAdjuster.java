package com.acme.finance.revrec.contract.window;

public record PercentBatchedContractForecastAdjuster(double percent) implements BatchedContractForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedContractForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
