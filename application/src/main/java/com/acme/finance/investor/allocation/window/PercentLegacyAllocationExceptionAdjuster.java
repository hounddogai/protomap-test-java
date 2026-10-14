package com.acme.finance.investor.allocation.window;

public record PercentLegacyAllocationExceptionAdjuster(double percent) implements LegacyAllocationExceptionStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAllocationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
