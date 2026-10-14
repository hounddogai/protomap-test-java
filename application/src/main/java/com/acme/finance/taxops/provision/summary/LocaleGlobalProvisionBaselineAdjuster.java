package com.acme.finance.taxops.provision.summary;

import java.util.Map;

public record LocaleGlobalProvisionBaselineAdjuster(
        Map<String, Double> factors) implements GlobalProvisionBaselineFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(GlobalProvisionBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
