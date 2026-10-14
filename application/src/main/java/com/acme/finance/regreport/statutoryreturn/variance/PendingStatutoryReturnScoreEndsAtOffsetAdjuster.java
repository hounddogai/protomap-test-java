package com.acme.finance.regreport.statutoryreturn.variance;

public record PendingStatutoryReturnScoreEndsAtOffsetAdjuster(
        double weight) implements PendingStatutoryReturnScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PendingStatutoryReturnScore item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
