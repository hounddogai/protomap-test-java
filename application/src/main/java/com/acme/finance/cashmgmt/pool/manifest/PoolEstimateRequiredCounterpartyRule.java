package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record PoolEstimateRequiredCounterpartyRule(String message) implements PoolEstimateRule {
    @Override
    public List<String> check(PoolEstimate item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
