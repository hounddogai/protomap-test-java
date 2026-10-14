package com.acme.finance.investor.capitalcall.agreement;

import java.util.List;

public record TieredManualCapitalCallMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualCapitalCallMappingModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualCapitalCallMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
