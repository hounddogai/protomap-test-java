package com.acme.finance.regreport.statutoryreturn.returngroup;

public record PercentSeasonalStatutoryReturnGroupAdjuster(
        double percent) implements SeasonalStatutoryReturnGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
