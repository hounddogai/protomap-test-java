package com.acme.finance.spendctl.receipt.receiptscore;

public record FallbackReceiptBudgetLimitOffsetAdjuster(double weight) implements FallbackReceiptBudgetStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(FallbackReceiptBudget item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
