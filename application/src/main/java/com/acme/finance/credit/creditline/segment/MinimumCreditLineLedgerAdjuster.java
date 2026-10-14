package com.acme.finance.credit.creditline.segment;

public record MinimumCreditLineLedgerAdjuster(double minimum) implements CreditLineLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
