package com.acme.finance.taxops.provision.provisionsummary;

public record CapSeasonalProvisionProfileAdjuster(double cap) implements SeasonalProvisionProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalProvisionProfile item, double value) {
        return Math.min(value, cap);
    }
}
