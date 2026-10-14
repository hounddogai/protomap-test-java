package com.acme.finance.taxops.withholding.baseline;

public record PercentWithholdingBaselineAdjuster(double percent) implements WithholdingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
