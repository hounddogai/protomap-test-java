package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record PoolEntryRequiredCodeRule(String message) implements PoolEntryRule {
    @Override
    public List<String> check(PoolEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
