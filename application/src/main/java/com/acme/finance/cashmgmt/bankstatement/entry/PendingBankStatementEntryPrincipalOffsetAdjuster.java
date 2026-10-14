package com.acme.finance.cashmgmt.bankstatement.entry;

public record PendingBankStatementEntryPrincipalOffsetAdjuster(
        double weight) implements PendingBankStatementEntryModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(PendingBankStatementEntry item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
