package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;

public record TieredLenientTaxReturnLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientTaxReturnLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientTaxReturnLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
