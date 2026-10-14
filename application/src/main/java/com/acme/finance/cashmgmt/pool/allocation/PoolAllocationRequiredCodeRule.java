package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record PoolAllocationRequiredCodeRule(String message) implements PoolAllocationRule {
    @Override
    public List<String> check(PoolAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
