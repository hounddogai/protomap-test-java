package com.acme.finance.taxops.provision.recorditem;

public record MinimumProvisionSummaryAdjuster(double minimum) implements ProvisionSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
