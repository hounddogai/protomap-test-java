package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationEntryRequiredSourceRule(String message) implements GlobalAllocationEntryRule {
    @Override
    public List<String> check(GlobalAllocationEntry item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
