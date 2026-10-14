package com.acme.finance.credit.covenant.rollup;

public record CovenantDigestEndsAtOffsetAdjuster(double weight) implements CovenantDigestStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(CovenantDigest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
