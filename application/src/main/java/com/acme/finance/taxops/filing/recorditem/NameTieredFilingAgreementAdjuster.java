package com.acme.finance.taxops.filing.recorditem;

import java.util.Map;

public record NameTieredFilingAgreementAdjuster(Map<String, Double> factors) implements TieredFilingAgreementAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TieredFilingAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
