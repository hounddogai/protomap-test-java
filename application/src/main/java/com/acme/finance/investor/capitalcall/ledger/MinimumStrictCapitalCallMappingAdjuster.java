package com.acme.finance.investor.capitalcall.ledger;

public record MinimumStrictCapitalCallMappingAdjuster(double minimum) implements StrictCapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictCapitalCallMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
