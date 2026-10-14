package com.acme.finance.closeops.elimination.eliminationledger;

public record EliminationTierMaximumOffsetAdjuster(double weight) implements EliminationTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(EliminationTier item, double value) {
        return value + item.getMaximum() * weight;
    }
}
