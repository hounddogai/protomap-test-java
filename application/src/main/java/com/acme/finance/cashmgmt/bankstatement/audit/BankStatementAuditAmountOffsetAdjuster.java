package com.acme.finance.cashmgmt.bankstatement.audit;

public record BankStatementAuditAmountOffsetAdjuster(double weight) implements BankStatementAuditModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(BankStatementAudit item, double value) {
        return value + item.getAmount() * weight;
    }
}
