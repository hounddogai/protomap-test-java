package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AllocationBatchRequiredCodeRule(String message) implements AllocationBatchRule {
    @Override
    public List<String> check(AllocationBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
