package com.acme.finance.taxops.provision.provisionsummary;

public record PercentSeasonalProvisionProfileAdjuster(double percent) implements SeasonalProvisionProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalProvisionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
