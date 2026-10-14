package com.acme.finance.leasing.amortization.amortizationcycle;

public record AmortizationSegmentMarginOffsetAdjuster(double weight) implements AmortizationSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(AmortizationSegment item, double value) {
        return value + item.getMargin() * weight;
    }
}
