package com.acme.finance.taxops.provision.schedule;

public record ProvisionBundleFxRateOffsetAdjuster(double weight) implements ProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(ProvisionBundle item, double value) {
        return value + item.getFxRate() * weight;
    }
}
