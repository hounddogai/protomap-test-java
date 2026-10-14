package com.acme.finance.credit.covenant.rollup;

public record CovenantTierScoreOffsetAdjuster(double weight) implements CovenantTierStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(CovenantTier item, double value) {
        return value + item.getScore() * weight;
    }
}
