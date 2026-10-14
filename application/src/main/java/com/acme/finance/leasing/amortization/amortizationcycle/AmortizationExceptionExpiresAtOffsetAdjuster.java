package com.acme.finance.leasing.amortization.amortizationcycle;

public record AmortizationExceptionExpiresAtOffsetAdjuster(double weight) implements AmortizationExceptionFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(AmortizationException item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
