package com.acme.finance.taxops.nexus.proposal;

public record NexusEntryMarginOffsetAdjuster(double weight) implements NexusEntryFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(NexusEntry item, double value) {
        return value + item.getMargin() * weight;
    }
}
