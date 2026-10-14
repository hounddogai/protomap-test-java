package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public record PercentSeasonalStatutoryReturnBundleAdjuster(
        double percent) implements SeasonalStatutoryReturnBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
