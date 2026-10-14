package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public record DistributionProfileRequiredLabelRule(String message) implements DistributionProfileRule {
    @Override
    public List<String> check(DistributionProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
