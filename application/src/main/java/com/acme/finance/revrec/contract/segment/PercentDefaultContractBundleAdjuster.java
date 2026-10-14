package com.acme.finance.revrec.contract.segment;

public record PercentDefaultContractBundleAdjuster(double percent) implements DefaultContractBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultContractBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
