package com.acme.finance.taxops.filing.threshold;

import java.util.ArrayList;
import java.util.List;

public record FilingThresholdRequiredRegionRule(String message) implements FilingThresholdRule {
    @Override
    public List<String> check(FilingThreshold item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
