package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictCapitalCallMappingAdjuster(double step) implements StrictCapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictCapitalCallMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
