package com.acme.finance.taxops.provision.provisionsummary;

public record MinimumProvisionSlotAdjuster(double minimum) implements ProvisionSlotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
