package com.acme.finance.taxops.withholding.bundle;

import java.util.Map;

public record NameWithholdingBundleAdjuster(Map<String, Double> factors) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
