package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record AllocationProfileRequiredNameRule(String message) implements AllocationProfileRule {
    @Override
    public List<String> check(AllocationProfile item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
