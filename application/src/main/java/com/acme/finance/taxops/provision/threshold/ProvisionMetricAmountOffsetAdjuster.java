package com.acme.finance.taxops.provision.threshold;

public record ProvisionMetricAmountOffsetAdjuster(double weight) implements ProvisionMetricModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ProvisionMetric item, double value) {
        return value + item.getAmount() * weight;
    }
}
