package com.acme.finance.taxops.taxlot.cycle;

import java.util.Map;

public record TitleTaxLotCycleAdjuster(Map<String, Double> factors) implements TaxLotCycleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxLotCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
