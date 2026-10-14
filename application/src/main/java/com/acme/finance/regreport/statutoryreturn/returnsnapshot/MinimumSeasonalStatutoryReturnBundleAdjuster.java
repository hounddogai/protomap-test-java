package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

public record MinimumSeasonalStatutoryReturnBundleAdjuster(
        double minimum) implements SeasonalStatutoryReturnBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalStatutoryReturnBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
