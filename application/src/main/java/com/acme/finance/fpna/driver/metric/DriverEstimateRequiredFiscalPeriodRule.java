package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverEstimateRequiredFiscalPeriodRule(String message) implements DriverEstimateRule {
    @Override
    public List<String> check(DriverEstimate item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
