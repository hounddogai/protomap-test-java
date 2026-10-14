package com.acme.finance.cashmgmt.bankstatement.statementdraft;

public record RollingBankStatementDraftStartsAtOffsetAdjuster(
        double weight) implements RollingBankStatementDraftModifier {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(RollingBankStatementDraft item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
