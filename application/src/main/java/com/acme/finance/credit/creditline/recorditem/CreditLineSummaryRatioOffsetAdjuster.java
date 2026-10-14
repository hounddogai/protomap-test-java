package com.acme.finance.credit.creditline.recorditem;

public record CreditLineSummaryRatioOffsetAdjuster(double weight) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        return value + item.getRatio() * weight;
    }
}
