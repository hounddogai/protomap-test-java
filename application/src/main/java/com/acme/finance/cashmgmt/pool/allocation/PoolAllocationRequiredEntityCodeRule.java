package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record PoolAllocationRequiredEntityCodeRule(String message) implements PoolAllocationRule {
    @Override
    public List<String> check(PoolAllocation item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
