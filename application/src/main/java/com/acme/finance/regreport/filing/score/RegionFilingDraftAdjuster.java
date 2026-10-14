package com.acme.finance.regreport.filing.score;

import java.util.Map;

public record RegionFilingDraftAdjuster(Map<String, Double> factors) implements FilingDraftAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
