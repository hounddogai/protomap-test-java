package com.acme.finance.revrec.deferral.rollup;

import java.util.Map;

public record LabelPrimaryDeferralSummaryAdjuster(Map<String, Double> factors) implements PrimaryDeferralSummaryFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryDeferralSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
