package com.acme.finance.regreport.filing.estimate;

public record PercentPrimaryFilingExceptionAdjuster(double percent) implements PrimaryFilingExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryFilingException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
