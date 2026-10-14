package com.acme.finance.taxops.taxreturn.recorditem;

public record ScheduledTaxReturnRecordUpdatedAtOffsetAdjuster(double weight) implements ScheduledTaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduledTaxReturnRecord item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
