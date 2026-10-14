package com.acme.finance.investor.fund.budget;

public record FundBudgetValueDateOffsetAdjuster(double weight) implements FundBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(FundBudget item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
