package com.acme.finance.investor.capitalcall.ledger;

import java.util.List;

public record TieredStrictCapitalCallMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictCapitalCallMappingFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictCapitalCallMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
