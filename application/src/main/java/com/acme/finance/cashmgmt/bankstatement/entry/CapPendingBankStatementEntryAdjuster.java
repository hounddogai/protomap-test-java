package com.acme.finance.cashmgmt.bankstatement.entry;

public record CapPendingBankStatementEntryAdjuster(double cap) implements PendingBankStatementEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingBankStatementEntry item, double value) {
        return Math.min(value, cap);
    }
}
