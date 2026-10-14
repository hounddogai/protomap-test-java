package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public record AllocationExceptionNameLengthRule(int maxLength) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
