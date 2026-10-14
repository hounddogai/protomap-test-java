package com.acme.finance.cashmgmt.pool.target;

import java.util.ArrayList;
import java.util.List;

public record PoolBaselineLabelLengthRule(int maxLength) implements PoolBaselineRule {
    @Override
    public List<String> check(PoolBaseline item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
