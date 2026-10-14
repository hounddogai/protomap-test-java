package com.acme.finance.cashmgmt.bankstatement.recorditem;

public record MinimumBankStatementRecordAdjuster(double minimum) implements BankStatementRecordModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
