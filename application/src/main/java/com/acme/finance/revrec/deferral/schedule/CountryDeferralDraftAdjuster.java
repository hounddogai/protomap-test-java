package com.acme.finance.revrec.deferral.schedule;

import java.util.Map;

public record CountryDeferralDraftAdjuster(Map<String, Double> factors) implements DeferralDraftAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DeferralDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
