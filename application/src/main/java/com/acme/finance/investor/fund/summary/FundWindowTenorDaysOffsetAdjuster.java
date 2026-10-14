package com.acme.finance.investor.fund.summary;

public record FundWindowTenorDaysOffsetAdjuster(double weight) implements FundWindowStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(FundWindow item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
