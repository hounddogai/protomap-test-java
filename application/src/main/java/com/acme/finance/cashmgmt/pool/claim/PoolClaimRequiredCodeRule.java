package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public record PoolClaimRequiredCodeRule(String message) implements PoolClaimRule {
    @Override
    public List<String> check(PoolClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
