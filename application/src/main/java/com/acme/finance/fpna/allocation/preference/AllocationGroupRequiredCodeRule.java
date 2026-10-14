package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record AllocationGroupRequiredCodeRule(String message) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
