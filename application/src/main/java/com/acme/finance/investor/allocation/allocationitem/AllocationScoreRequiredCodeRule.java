package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationScoreRequiredCodeRule(String message) implements AllocationScoreRule {
    @Override
    public List<String> check(AllocationScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
