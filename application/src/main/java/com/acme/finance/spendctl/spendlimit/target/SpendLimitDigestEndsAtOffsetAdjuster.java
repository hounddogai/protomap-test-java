package com.acme.finance.spendctl.spendlimit.target;

public record SpendLimitDigestEndsAtOffsetAdjuster(double weight) implements SpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(SpendLimitDigest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
