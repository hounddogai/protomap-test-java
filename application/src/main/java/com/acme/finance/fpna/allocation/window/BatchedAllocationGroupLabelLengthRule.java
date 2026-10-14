package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationGroupLabelLengthRule(int maxLength) implements BatchedAllocationGroupRule {
    @Override
    public List<String> check(BatchedAllocationGroup item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
