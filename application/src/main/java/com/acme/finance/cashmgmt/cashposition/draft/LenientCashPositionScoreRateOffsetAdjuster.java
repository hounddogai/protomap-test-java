package com.acme.finance.cashmgmt.cashposition.draft;

public record LenientCashPositionScoreRateOffsetAdjuster(double weight) implements LenientCashPositionScoreStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(LenientCashPositionScore item, double value) {
        return value + item.getRate() * weight;
    }
}
