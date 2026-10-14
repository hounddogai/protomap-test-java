package com.acme.finance.closeops.elimination.window;

public record EliminationSlotSequenceOffsetAdjuster(double weight) implements EliminationSlotFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(EliminationSlot item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
