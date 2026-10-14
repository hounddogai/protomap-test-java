package com.acme.finance.credit.covenant.claim;

public record CovenantBundleScoreOffsetAdjuster(double weight) implements CovenantBundleModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(CovenantBundle item, double value) {
        return value + item.getScore() * weight;
    }
}
