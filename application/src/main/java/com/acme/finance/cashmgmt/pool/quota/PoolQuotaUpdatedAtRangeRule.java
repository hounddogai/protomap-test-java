package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public record PoolQuotaUpdatedAtRangeRule(int min, int max) implements PoolQuotaRule {
    @Override
    public List<String> check(PoolQuota item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
