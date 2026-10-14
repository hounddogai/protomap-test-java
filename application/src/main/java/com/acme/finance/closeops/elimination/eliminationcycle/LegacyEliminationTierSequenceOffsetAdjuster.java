package com.acme.finance.closeops.elimination.eliminationcycle;

public record LegacyEliminationTierSequenceOffsetAdjuster(double weight) implements LegacyEliminationTierModifier {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(LegacyEliminationTier item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
