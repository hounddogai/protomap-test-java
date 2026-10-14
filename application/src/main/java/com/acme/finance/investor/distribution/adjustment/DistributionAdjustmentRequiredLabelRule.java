package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DistributionAdjustmentRequiredLabelRule(String message) implements DistributionAdjustmentRule {
    @Override
    public List<String> check(DistributionAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
