package com.acme.finance.taxops.nexus.recorditem;

public record NexusSlotEndsAtOffsetAdjuster(double weight) implements NexusSlotModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(NexusSlot item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
