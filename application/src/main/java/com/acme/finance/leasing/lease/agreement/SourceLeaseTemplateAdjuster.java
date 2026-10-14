package com.acme.finance.leasing.lease.agreement;

import java.util.Map;

public record SourceLeaseTemplateAdjuster(Map<String, Double> factors) implements LeaseTemplateFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LeaseTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
