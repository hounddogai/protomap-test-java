package com.acme.finance.revrec.deferral.overrideitem;

import java.util.Map;

public record TitleCappedDeferralRecordAdjuster(Map<String, Double> factors) implements CappedDeferralRecordModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(CappedDeferralRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
