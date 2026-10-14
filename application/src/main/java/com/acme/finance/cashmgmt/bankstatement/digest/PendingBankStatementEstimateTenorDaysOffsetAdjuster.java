package com.acme.finance.cashmgmt.bankstatement.digest;

public record PendingBankStatementEstimateTenorDaysOffsetAdjuster(
        double weight) implements PendingBankStatementEstimateStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(PendingBankStatementEstimate item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
