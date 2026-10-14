package com.acme.finance.leasing.lease.rollup;

public record LeaseDigestSequenceOffsetAdjuster(double weight) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
