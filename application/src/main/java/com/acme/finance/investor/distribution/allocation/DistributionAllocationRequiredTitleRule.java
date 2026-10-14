package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record DistributionAllocationRequiredTitleRule(String message) implements DistributionAllocationRule {
    @Override
    public List<String> check(DistributionAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
