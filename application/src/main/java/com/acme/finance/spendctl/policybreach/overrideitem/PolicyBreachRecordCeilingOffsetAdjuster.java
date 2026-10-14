package com.acme.finance.spendctl.policybreach.overrideitem;

public record PolicyBreachRecordCeilingOffsetAdjuster(double weight) implements PolicyBreachRecordStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachRecord item, double value) {
        return value + item.getCeiling() * weight;
    }
}
