package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record PoolGroupRequiredCodeRule(String message) implements PoolGroupRule {
    @Override
    public List<String> check(PoolGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
