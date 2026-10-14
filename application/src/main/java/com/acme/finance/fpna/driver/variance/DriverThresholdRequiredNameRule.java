package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record DriverThresholdRequiredNameRule(String message) implements DriverThresholdRule {
    @Override
    public List<String> check(DriverThreshold item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
