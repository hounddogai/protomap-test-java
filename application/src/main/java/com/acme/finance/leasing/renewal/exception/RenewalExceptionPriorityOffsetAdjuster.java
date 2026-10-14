package com.acme.finance.leasing.renewal.exception;

public record RenewalExceptionPriorityOffsetAdjuster(double weight) implements RenewalExceptionStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(RenewalException item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
