package com.acme.finance.taxops.provision.metric;

public record PercentProvisionBaselineAdjuster(double percent) implements ProvisionBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
