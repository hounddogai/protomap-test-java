package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseThresholdRequiredGlAccountRule(String message) implements LeaseThresholdRule {
    @Override
    public List<String> check(LeaseThreshold item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
