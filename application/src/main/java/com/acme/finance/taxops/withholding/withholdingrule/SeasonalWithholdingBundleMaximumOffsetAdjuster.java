package com.acme.finance.taxops.withholding.withholdingrule;

public record SeasonalWithholdingBundleMaximumOffsetAdjuster(double weight) implements SeasonalWithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(SeasonalWithholdingBundle item, double value) {
        return value + item.getMaximum() * weight;
    }
}
