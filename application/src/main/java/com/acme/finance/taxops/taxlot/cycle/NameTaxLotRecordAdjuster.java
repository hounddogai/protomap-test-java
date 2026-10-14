package com.acme.finance.taxops.taxlot.cycle;

import java.util.Map;

public record NameTaxLotRecordAdjuster(Map<String, Double> factors) implements TaxLotRecordFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TaxLotRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
