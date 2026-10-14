package com.acme.finance.regreport.statutoryreturn.draft;

public record StatutoryReturnScoreUpdatedAtOffsetAdjuster(double weight) implements StatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnScore item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
