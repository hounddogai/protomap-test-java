package com.acme.finance.credit.limitbreach.baseline;

public record PendingLimitBreachDigestCostOffsetAdjuster(double weight) implements PendingLimitBreachDigestModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PendingLimitBreachDigest item, double value) {
        return value + item.getCost() * weight;
    }
}
