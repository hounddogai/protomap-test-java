package com.acme.finance.credit.creditline.segment;

import java.util.Map;

public record LabelScheduledCreditLineManifestAdjuster(
        Map<String, Double> factors) implements ScheduledCreditLineManifestFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledCreditLineManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
