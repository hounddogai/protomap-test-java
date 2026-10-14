package com.acme.finance.investor.fund.target;

public record FundGroupLimitOffsetAdjuster(double weight) implements FundGroupFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(FundGroup item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
