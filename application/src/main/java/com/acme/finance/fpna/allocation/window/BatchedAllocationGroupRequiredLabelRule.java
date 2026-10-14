package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationGroupRequiredLabelRule(String message) implements BatchedAllocationGroupRule {
    @Override
    public List<String> check(BatchedAllocationGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
