package com.acme.finance.cashmgmt.bankstatement.audit;

public record CapBankStatementAuditAdjuster(double cap) implements BankStatementAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementAudit item, double value) {
        return Math.min(value, cap);
    }
}
