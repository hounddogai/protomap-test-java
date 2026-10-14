package com.acme.finance.investor.fund.budget;

public record MinimumFundBudgetAdjuster(double minimum) implements FundBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
