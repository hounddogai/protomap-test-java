package com.acme.finance.revrec.contract.window;

public record BatchedContractForecastMinimumOffsetAdjuster(double weight) implements BatchedContractForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(BatchedContractForecast item, double value) {
        return value + item.getMinimum() * weight;
    }
}
