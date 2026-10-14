package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.List;

public record PoolMappingLabelLengthRule(int maxLength) implements PoolMappingRule {
    @Override
    public List<String> check(PoolMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
