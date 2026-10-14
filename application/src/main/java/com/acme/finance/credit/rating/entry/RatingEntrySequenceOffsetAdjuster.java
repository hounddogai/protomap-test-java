package com.acme.finance.credit.rating.entry;

public record RatingEntrySequenceOffsetAdjuster(double weight) implements RatingEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(RatingEntry item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
