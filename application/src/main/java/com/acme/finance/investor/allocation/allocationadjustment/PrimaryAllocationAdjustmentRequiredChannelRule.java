package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationAdjustmentRequiredChannelRule(
        String message) implements PrimaryAllocationAdjustmentRule {
    @Override
    public List<String> check(PrimaryAllocationAdjustment item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
