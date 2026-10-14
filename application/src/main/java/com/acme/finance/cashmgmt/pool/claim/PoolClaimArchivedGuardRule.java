package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public record PoolClaimArchivedGuardRule(double limit) implements PoolClaimRule {
    @Override
    public List<String> check(PoolClaim item) {
        if (item.isArchived() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while archived", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
