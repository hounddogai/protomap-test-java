package com.acme.finance.cashmgmt.cashposition.request;

public record CashPositionProfileMinimumOffsetAdjuster(double weight) implements CashPositionProfileFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(CashPositionProfile item, double value) {
        return value + item.getMinimum() * weight;
    }
}
