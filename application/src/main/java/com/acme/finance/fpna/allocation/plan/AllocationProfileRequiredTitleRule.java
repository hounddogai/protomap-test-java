package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public record AllocationProfileRequiredTitleRule(String message) implements AllocationProfileRule {
    @Override
    public List<String> check(AllocationProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
