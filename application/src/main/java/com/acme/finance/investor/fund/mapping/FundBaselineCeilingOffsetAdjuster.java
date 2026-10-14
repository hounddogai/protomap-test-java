package com.acme.finance.investor.fund.mapping;

public record FundBaselineCeilingOffsetAdjuster(double weight) implements FundBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(FundBaseline item, double value) {
        return value + item.getCeiling() * weight;
    }
}
