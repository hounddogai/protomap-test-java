package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record PoolAssignmentLabelLengthRule(int maxLength) implements PoolAssignmentRule {
    @Override
    public List<String> check(PoolAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
