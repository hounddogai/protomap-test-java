package com.acme.finance.regreport.filing.baseline;

public record PercentCappedFilingBaselineAdjuster(double percent) implements CappedFilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedFilingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
