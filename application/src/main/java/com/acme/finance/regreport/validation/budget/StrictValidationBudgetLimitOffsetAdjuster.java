package com.acme.finance.regreport.validation.budget;

public record StrictValidationBudgetLimitOffsetAdjuster(double weight) implements StrictValidationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(StrictValidationBudget item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
