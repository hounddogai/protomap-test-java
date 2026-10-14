package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedProvisionForecastAdjuster(double step) implements BatchedProvisionForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedProvisionForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
