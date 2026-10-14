package com.acme.finance.cashmgmt.bankstatement.quota;

public record RegionalBankStatementQuotaCapacityOffsetAdjuster(
        double weight) implements RegionalBankStatementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(RegionalBankStatementQuota item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
