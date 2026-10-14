package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public record PoolClaimRequiredLabelRule(String message) implements PoolClaimRule {
    @Override
    public List<String> check(PoolClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
