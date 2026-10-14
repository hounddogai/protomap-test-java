package com.acme.finance.cashmgmt.bankstatement.audit;

public record ManualBankStatementGroupValueDateOffsetAdjuster(
        double weight) implements ManualBankStatementGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(ManualBankStatementGroup item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
