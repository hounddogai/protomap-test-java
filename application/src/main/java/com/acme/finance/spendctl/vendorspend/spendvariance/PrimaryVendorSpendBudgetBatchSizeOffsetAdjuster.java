package com.acme.finance.spendctl.vendorspend.spendvariance;

public record PrimaryVendorSpendBudgetBatchSizeOffsetAdjuster(
        double weight) implements PrimaryVendorSpendBudgetModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PrimaryVendorSpendBudget item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
