package com.acme.finance.closeops.periodclose.mapping;

public record PeriodCloseMappingMarginOffsetAdjuster(double weight) implements PeriodCloseMappingModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseMapping item, double value) {
        return value + item.getMargin() * weight;
    }
}
