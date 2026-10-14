package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.Map;

public record LocaleCappedRenewalDraftAdjuster(Map<String, Double> factors) implements CappedRenewalDraftFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CappedRenewalDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
