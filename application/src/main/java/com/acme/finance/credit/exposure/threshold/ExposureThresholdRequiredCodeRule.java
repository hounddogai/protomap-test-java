package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public record ExposureThresholdRequiredCodeRule(String message) implements ExposureThresholdRule {
    @Override
    public List<String> check(ExposureThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
