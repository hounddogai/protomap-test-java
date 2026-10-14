package com.acme.finance.credit.exposure.variance;

import java.util.Map;

public record NameCappedExposureRecordAdjuster(Map<String, Double> factors) implements CappedExposureRecordStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CappedExposureRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
