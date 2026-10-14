package com.acme.finance.closeops.periodclose.mapping;

public record PeriodCloseGroupCreatedAtOffsetAdjuster(double weight) implements PeriodCloseGroupStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseGroup item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
