package com.acme.finance.closeops.periodclose.budget;

import java.util.Map;

public record NamePeriodCloseLedgerAdjuster(Map<String, Double> factors) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
