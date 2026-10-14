package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record AllocationBaselineNameLengthRule(int maxLength) implements AllocationBaselineRule {
    @Override
    public List<String> check(AllocationBaseline item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
