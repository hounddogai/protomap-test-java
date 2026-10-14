package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;

public record TieredStandalonePriceLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
