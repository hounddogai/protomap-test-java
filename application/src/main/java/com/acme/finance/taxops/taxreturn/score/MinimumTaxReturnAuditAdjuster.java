package com.acme.finance.taxops.taxreturn.score;

public record MinimumTaxReturnAuditAdjuster(double minimum) implements TaxReturnAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
