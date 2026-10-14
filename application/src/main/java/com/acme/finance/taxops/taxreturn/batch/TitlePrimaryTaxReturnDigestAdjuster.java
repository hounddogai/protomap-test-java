package com.acme.finance.taxops.taxreturn.batch;

import java.util.Map;

public record TitlePrimaryTaxReturnDigestAdjuster(Map<String, Double> factors) implements PrimaryTaxReturnDigestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryTaxReturnDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
