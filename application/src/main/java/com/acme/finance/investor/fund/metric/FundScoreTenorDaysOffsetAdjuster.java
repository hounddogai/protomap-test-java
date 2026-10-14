package com.acme.finance.investor.fund.metric;

public record FundScoreTenorDaysOffsetAdjuster(double weight) implements FundScoreStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(FundScore item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
