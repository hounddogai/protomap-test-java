package com.acme.finance.revrec.performanceobligation.entry;

public record PerformanceObligationEntryDiscountOffsetAdjuster(
        double weight) implements PerformanceObligationEntryModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationEntry item, double value) {
        return value + item.getDiscount() * weight;
    }
}
