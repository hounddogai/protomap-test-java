package com.acme.finance.investor.capitalcall.metric;

import java.util.Map;

public record NameDefaultCapitalCallDraftAdjuster(
        Map<String, Double> factors) implements DefaultCapitalCallDraftModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DefaultCapitalCallDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
