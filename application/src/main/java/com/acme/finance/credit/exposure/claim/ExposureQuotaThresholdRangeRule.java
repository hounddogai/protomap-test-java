package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public record ExposureQuotaThresholdRangeRule(double min, double max) implements ExposureQuotaRule {
    @Override
    public List<String> check(ExposureQuota item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
