package com.acme.finance.taxops.taxreturn.plan;

public record ScheduledTaxReturnRequestUpdatedAtOffsetAdjuster(double weight) implements ScheduledTaxReturnRequestStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduledTaxReturnRequest item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
