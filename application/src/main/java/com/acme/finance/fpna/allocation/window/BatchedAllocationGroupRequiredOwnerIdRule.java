package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationGroupRequiredOwnerIdRule(String message) implements BatchedAllocationGroupRule {
    @Override
    public List<String> check(BatchedAllocationGroup item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
