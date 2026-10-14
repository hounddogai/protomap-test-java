package com.acme.finance.investor.fund.budget;

public record PercentFundBudgetAdjuster(double percent) implements FundBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
