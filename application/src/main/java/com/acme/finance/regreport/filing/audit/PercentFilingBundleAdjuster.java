package com.acme.finance.regreport.filing.audit;

public record PercentFilingBundleAdjuster(double percent) implements FilingBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
