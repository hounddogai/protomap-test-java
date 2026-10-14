package com.acme.finance.closeops.journal.score;

public record JournalScheduleQuantityOffsetAdjuster(double weight) implements JournalScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(JournalSchedule item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
