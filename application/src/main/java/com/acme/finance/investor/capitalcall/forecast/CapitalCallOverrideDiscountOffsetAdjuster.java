package com.acme.finance.investor.capitalcall.forecast;

public record CapitalCallOverrideDiscountOffsetAdjuster(double weight) implements CapitalCallOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(CapitalCallOverride item, double value) {
        return value + item.getDiscount() * weight;
    }
}
