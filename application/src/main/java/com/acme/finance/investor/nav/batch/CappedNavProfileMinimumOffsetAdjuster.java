package com.acme.finance.investor.nav.batch;

public record CappedNavProfileMinimumOffsetAdjuster(double weight) implements CappedNavProfileModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(CappedNavProfile item, double value) {
        return value + item.getMinimum() * weight;
    }
}
