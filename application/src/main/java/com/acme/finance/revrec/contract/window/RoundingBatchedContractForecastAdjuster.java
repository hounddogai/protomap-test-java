package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedContractForecastAdjuster(double step) implements BatchedContractForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedContractForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
