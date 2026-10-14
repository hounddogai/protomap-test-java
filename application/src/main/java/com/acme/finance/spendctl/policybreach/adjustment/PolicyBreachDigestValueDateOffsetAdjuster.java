package com.acme.finance.spendctl.policybreach.adjustment;

public record PolicyBreachDigestValueDateOffsetAdjuster(double weight) implements PolicyBreachDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachDigest item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
