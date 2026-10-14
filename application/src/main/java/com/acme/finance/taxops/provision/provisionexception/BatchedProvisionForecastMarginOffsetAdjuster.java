package com.acme.finance.taxops.provision.provisionexception;

public record BatchedProvisionForecastMarginOffsetAdjuster(double weight) implements BatchedProvisionForecastModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(BatchedProvisionForecast item, double value) {
        return value + item.getMargin() * weight;
    }
}
