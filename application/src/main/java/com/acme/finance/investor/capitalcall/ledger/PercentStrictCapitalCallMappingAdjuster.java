package com.acme.finance.investor.capitalcall.ledger;

public record PercentStrictCapitalCallMappingAdjuster(double percent) implements StrictCapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictCapitalCallMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
