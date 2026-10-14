package com.acme.finance.taxops.taxlot.bundle;

import java.util.Map;

public record RegionAdaptiveTaxLotDraftAdjuster(Map<String, Double> factors) implements AdaptiveTaxLotDraftFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(AdaptiveTaxLotDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
