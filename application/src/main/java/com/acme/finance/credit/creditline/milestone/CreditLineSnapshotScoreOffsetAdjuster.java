package com.acme.finance.credit.creditline.milestone;

public record CreditLineSnapshotScoreOffsetAdjuster(double weight) implements CreditLineSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(CreditLineSnapshot item, double value) {
        return value + item.getScore() * weight;
    }
}
