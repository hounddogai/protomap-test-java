package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureMetricFiscalPeriodLengthRule(int maxLength) implements AdaptiveExposureMetricRule {
    @Override
    public List<String> check(AdaptiveExposureMetric item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
