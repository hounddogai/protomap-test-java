package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;

public record TieredDefaultTaxLotDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultTaxLotDraftModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultTaxLotDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
