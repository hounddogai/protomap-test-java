package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public record AllocationMappingRequiredPhoneRule(String message) implements AllocationMappingRule {
    @Override
    public List<String> check(AllocationMapping item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
