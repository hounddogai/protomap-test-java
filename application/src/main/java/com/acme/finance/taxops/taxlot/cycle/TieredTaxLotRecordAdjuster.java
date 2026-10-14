package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;

public record TieredTaxLotRecordAdjuster(List<Double> bounds, List<Double> rates) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
