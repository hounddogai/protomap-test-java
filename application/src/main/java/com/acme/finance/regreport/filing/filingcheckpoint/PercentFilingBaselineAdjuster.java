package com.acme.finance.regreport.filing.filingcheckpoint;

public record PercentFilingBaselineAdjuster(double percent) implements FilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
