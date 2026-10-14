package com.acme.finance.taxops.filing.filingclaim;

import java.util.Map;

public record LocaleFilingDraftAdjuster(Map<String, Double> factors) implements FilingDraftStep {
    @Override
    public String describe() {
        return "by locale";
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
