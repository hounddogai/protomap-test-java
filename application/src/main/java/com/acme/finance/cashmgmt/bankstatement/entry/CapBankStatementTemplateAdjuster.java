package com.acme.finance.cashmgmt.bankstatement.entry;

public record CapBankStatementTemplateAdjuster(double cap) implements BankStatementTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementTemplate item, double value) {
        return Math.min(value, cap);
    }
}
