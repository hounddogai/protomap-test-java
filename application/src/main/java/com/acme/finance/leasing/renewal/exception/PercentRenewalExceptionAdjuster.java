package com.acme.finance.leasing.renewal.exception;

public record PercentRenewalExceptionAdjuster(double percent) implements RenewalExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
