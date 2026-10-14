package com.acme.finance.cashmgmt.pool.milestone;

import java.util.ArrayList;
import java.util.List;

public record PoolScoreRequiredCodeRule(String message) implements PoolScoreRule {
    @Override
    public List<String> check(PoolScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
