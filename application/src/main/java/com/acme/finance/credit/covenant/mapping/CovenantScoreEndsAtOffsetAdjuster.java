package com.acme.finance.credit.covenant.mapping;

public record CovenantScoreEndsAtOffsetAdjuster(double weight) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
