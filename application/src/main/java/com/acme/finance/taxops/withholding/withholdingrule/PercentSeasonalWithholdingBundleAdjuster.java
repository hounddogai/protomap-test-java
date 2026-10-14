package com.acme.finance.taxops.withholding.withholdingrule;

public record PercentSeasonalWithholdingBundleAdjuster(double percent) implements SeasonalWithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalWithholdingBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
