package com.acme.finance.taxops.provision.summary;

public record MinimumGlobalProvisionBaselineAdjuster(double minimum) implements GlobalProvisionBaselineFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalProvisionBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
