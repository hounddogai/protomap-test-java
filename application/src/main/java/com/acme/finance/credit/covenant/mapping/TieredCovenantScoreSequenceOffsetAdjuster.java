package com.acme.finance.credit.covenant.mapping;

public record TieredCovenantScoreSequenceOffsetAdjuster(double weight) implements TieredCovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(TieredCovenantScore item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
