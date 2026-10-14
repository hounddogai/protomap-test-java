package com.acme.finance.investor.distribution.threshold;

import java.util.ArrayList;
import java.util.List;

public record DistributionThresholdRequiredCurrencyRule(String message) implements DistributionThresholdRule {
    @Override
    public List<String> check(DistributionThreshold item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
