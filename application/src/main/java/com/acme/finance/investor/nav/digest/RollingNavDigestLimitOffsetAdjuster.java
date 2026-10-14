package com.acme.finance.investor.nav.digest;

public record RollingNavDigestLimitOffsetAdjuster(double weight) implements RollingNavDigestModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(RollingNavDigest item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
