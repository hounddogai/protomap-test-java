package com.acme.finance.cashmgmt.bankstatement.entry;

public record MinimumBankStatementTemplateAdjuster(double minimum) implements BankStatementTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
