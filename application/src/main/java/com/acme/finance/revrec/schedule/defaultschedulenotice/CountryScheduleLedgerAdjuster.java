package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.Map;

public record CountryScheduleLedgerAdjuster(Map<String, Double> factors) implements ScheduleLedgerModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ScheduleLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
