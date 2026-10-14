package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PoolAllocationAllowedEntityCodeRule(List<String> allowed) implements PoolAllocationRule {
    @Override
    public List<String> check(PoolAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is missing", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
