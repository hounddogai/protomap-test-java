package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public record AllocationBundleRequiredDescriptionRule(String message) implements AllocationBundleRule {
    @Override
    public List<String> check(AllocationBundle item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
