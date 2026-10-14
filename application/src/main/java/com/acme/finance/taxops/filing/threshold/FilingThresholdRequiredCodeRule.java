package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public record FilingThresholdRequiredCodeRule(String message) implements FilingThresholdRule {
    @Override
    public List<String> check(FilingThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
