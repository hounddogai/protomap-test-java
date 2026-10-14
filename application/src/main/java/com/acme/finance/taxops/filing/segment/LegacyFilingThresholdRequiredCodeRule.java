package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyFilingThresholdRequiredCodeRule(String message) implements LegacyFilingThresholdRule {
    @Override
    public List<String> check(LegacyFilingThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
