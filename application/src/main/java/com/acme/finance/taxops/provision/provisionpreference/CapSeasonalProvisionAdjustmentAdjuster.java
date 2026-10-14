package com.acme.finance.taxops.provision.provisionpreference;

public record CapSeasonalProvisionAdjustmentAdjuster(double cap) implements SeasonalProvisionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalProvisionAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
