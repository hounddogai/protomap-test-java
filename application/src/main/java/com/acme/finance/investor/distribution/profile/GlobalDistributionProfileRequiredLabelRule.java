package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalDistributionProfileRequiredLabelRule(String message) implements GlobalDistributionProfileRule {
    @Override
    public List<String> check(GlobalDistributionProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
