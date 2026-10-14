package com.acme.finance.investor.fund.recorditem;

public record FundThresholdTenorDaysOffsetAdjuster(double weight) implements FundThresholdStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(FundThreshold item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
