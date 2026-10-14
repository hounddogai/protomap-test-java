package com.acme.finance.taxops.taxreturn.score;

public record RegionalTaxReturnScoreEndsAtOffsetAdjuster(double weight) implements RegionalTaxReturnScoreFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(RegionalTaxReturnScore item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
