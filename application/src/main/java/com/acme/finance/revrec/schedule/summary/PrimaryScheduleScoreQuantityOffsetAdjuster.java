package com.acme.finance.revrec.schedule.summary;

public record PrimaryScheduleScoreQuantityOffsetAdjuster(double weight) implements PrimaryScheduleScoreModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PrimaryScheduleScore item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
