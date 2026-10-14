package com.acme.finance.investor.fund.fundmetric;

public record CappedFundTargetMarginOffsetAdjuster(double weight) implements CappedFundTargetFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(CappedFundTarget item, double value) {
        return value + item.getMargin() * weight;
    }
}
