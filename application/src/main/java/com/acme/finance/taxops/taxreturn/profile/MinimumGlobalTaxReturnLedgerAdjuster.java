package com.acme.finance.taxops.taxreturn.profile;

public record MinimumGlobalTaxReturnLedgerAdjuster(double minimum) implements GlobalTaxReturnLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalTaxReturnLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
