package com.acme.finance.revrec.schedule.defaultschedulenotice;

public record ScheduleLedgerBatchSizeOffsetAdjuster(double weight) implements ScheduleLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ScheduleLedger item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
