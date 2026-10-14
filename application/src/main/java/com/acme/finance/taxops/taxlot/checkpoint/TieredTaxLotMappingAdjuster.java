package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.List;

public record TieredTaxLotMappingAdjuster(List<Double> bounds, List<Double> rates) implements TaxLotMappingFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
