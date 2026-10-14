package com.acme.finance.taxops.taxlot.schedule;

import java.util.Map;

public record LabelTaxLotLedgerAdjuster(Map<String, Double> factors) implements TaxLotLedgerStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TaxLotLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
