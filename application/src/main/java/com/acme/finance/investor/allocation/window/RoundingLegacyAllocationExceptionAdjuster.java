package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyAllocationExceptionAdjuster(double step) implements LegacyAllocationExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyAllocationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
