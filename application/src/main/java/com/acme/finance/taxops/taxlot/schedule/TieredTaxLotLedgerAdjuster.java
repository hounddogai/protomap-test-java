package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

public record TieredTaxLotLedgerAdjuster(List<Double> bounds, List<Double> rates) implements TaxLotLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
