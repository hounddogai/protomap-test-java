package com.acme.finance.cashmgmt.pool.target;

import java.util.ArrayList;
import java.util.List;

public record PoolBaselineCodeLengthRule(int maxLength) implements PoolBaselineRule {
    @Override
    public List<String> check(PoolBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
