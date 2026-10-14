package com.acme.finance.taxops.withholding.review;

import java.util.Map;

public record TitleGlobalWithholdingDigestAdjuster(
        Map<String, Double> factors) implements GlobalWithholdingDigestAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(GlobalWithholdingDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
