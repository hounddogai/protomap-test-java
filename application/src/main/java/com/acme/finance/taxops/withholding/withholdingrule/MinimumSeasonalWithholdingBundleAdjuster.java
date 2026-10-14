package com.acme.finance.taxops.withholding.withholdingrule;

public record MinimumSeasonalWithholdingBundleAdjuster(double minimum) implements SeasonalWithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalWithholdingBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
