package com.acme.finance.taxops.nexus.digest;

public record NexusDigestSequenceOffsetAdjuster(double weight) implements NexusDigestStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(NexusDigest item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
