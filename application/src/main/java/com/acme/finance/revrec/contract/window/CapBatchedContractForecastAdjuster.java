package com.acme.finance.revrec.contract.window;

public record CapBatchedContractForecastAdjuster(double cap) implements BatchedContractForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedContractForecast item, double value) {
        return Math.min(value, cap);
    }
}
