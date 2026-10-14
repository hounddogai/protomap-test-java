package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalThresholdRequiredUnitRule(String message) implements RenewalThresholdRule {
    @Override
    public List<String> check(RenewalThreshold item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
