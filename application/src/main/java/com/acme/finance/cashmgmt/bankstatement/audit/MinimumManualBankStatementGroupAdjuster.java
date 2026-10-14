package com.acme.finance.cashmgmt.bankstatement.audit;

public record MinimumManualBankStatementGroupAdjuster(double minimum) implements ManualBankStatementGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualBankStatementGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
