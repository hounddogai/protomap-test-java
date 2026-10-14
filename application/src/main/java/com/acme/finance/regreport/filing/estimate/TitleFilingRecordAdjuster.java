package com.acme.finance.regreport.filing.estimate;

import java.util.Map;

public record TitleFilingRecordAdjuster(Map<String, Double> factors) implements FilingRecordAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
