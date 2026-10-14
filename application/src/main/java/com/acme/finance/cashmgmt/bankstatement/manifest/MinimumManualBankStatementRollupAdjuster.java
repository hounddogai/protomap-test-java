package com.acme.finance.cashmgmt.bankstatement.manifest;

public record MinimumManualBankStatementRollupAdjuster(double minimum) implements ManualBankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualBankStatementRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
