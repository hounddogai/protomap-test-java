package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record PoolEstimateCodeLengthRule(int maxLength) implements PoolEstimateRule {
    @Override
    public List<String> check(PoolEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
