package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalThresholdRequiredCodeRule(String message) implements RenewalThresholdRule {
    @Override
    public List<String> check(RenewalThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
