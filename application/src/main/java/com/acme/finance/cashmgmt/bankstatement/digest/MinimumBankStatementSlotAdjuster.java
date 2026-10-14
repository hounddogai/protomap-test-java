package com.acme.finance.cashmgmt.bankstatement.digest;

public record MinimumBankStatementSlotAdjuster(double minimum) implements BankStatementSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
