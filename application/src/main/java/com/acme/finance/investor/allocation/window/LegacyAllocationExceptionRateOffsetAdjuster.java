package com.acme.finance.investor.allocation.window;

public record LegacyAllocationExceptionRateOffsetAdjuster(double weight) implements LegacyAllocationExceptionStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(LegacyAllocationException item, double value) {
        return value + item.getRate() * weight;
    }
}
