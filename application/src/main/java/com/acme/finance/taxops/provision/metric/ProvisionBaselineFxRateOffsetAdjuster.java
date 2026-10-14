package com.acme.finance.taxops.provision.metric;

public record ProvisionBaselineFxRateOffsetAdjuster(double weight) implements ProvisionBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(ProvisionBaseline item, double value) {
        return value + item.getFxRate() * weight;
    }
}
