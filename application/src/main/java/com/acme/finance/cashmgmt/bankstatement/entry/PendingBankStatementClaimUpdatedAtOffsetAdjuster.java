package com.acme.finance.cashmgmt.bankstatement.entry;

public record PendingBankStatementClaimUpdatedAtOffsetAdjuster(
        double weight) implements PendingBankStatementClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(PendingBankStatementClaim item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
