package com.acme.finance.investor.capitalcall.milestone;

import java.util.Map;

public record NameGlobalCapitalCallSlotAdjuster(Map<String, Double> factors) implements GlobalCapitalCallSlotFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalCapitalCallSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
