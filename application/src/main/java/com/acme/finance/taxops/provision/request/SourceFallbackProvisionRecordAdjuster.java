package com.acme.finance.taxops.provision.request;

import java.util.Map;

public record SourceFallbackProvisionRecordAdjuster(
        Map<String, Double> factors) implements FallbackProvisionRecordFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FallbackProvisionRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
