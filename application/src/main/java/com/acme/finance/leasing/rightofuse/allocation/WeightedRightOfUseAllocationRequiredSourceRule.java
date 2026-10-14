package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseAllocationRequiredSourceRule(
        String message) implements WeightedRightOfUseAllocationRule {
    @Override
    public List<String> check(WeightedRightOfUseAllocation item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
