package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.Map;

public record NameLenientTaxReturnLedgerAdjuster(Map<String, Double> factors) implements LenientTaxReturnLedgerStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientTaxReturnLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
