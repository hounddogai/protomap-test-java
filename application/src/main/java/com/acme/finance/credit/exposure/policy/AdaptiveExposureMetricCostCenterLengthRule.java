package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureMetricCostCenterLengthRule(int maxLength) implements AdaptiveExposureMetricRule {
    @Override
    public List<String> check(AdaptiveExposureMetric item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
