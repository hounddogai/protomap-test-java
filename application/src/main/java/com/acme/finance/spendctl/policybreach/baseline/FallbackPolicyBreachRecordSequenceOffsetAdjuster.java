package com.acme.finance.spendctl.policybreach.baseline;

public record FallbackPolicyBreachRecordSequenceOffsetAdjuster(
        double weight) implements FallbackPolicyBreachRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(FallbackPolicyBreachRecord item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
