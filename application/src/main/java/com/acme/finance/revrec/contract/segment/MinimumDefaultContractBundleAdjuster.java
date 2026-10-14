package com.acme.finance.revrec.contract.segment;

public record MinimumDefaultContractBundleAdjuster(double minimum) implements DefaultContractBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultContractBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
