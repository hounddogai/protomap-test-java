package com.acme.finance.taxops.taxlot.request;

import java.util.List;

public record TieredTaxLotRequestAdjuster(List<Double> bounds, List<Double> rates) implements TaxLotRequestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
