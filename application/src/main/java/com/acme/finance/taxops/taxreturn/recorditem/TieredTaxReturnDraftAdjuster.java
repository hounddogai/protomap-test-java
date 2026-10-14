package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;

public record TieredTaxReturnDraftAdjuster(List<Double> bounds, List<Double> rates) implements TaxReturnDraftModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxReturnDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
