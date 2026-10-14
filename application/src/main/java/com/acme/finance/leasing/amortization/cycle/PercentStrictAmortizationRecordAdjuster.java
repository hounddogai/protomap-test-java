package com.acme.finance.leasing.amortization.cycle;

public record PercentStrictAmortizationRecordAdjuster(double percent) implements StrictAmortizationRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictAmortizationRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
