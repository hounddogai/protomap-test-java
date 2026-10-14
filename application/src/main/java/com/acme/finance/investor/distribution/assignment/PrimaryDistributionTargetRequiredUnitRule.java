package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetRequiredUnitRule(String message) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
