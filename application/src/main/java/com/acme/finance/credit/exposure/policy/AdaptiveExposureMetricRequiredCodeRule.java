package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureMetricRequiredCodeRule(String message) implements AdaptiveExposureMetricRule {
    @Override
    public List<String> check(AdaptiveExposureMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
