package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.List;

public record TieredFilingBaselineAdjuster(List<Double> bounds, List<Double> rates) implements FilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
