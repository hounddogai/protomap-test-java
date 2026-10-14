package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public record PoolQuotaRequiredRegionRule(String message) implements PoolQuotaRule {
    @Override
    public List<String> check(PoolQuota item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
