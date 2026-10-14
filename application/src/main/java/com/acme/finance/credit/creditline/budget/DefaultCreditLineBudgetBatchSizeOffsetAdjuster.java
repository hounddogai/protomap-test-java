package com.acme.finance.credit.creditline.budget;

public record DefaultCreditLineBudgetBatchSizeOffsetAdjuster(double weight) implements DefaultCreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(DefaultCreditLineBudget item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
