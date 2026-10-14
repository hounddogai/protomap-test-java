package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;
import java.util.List;

public record PoolBatchCodeLengthRule(int maxLength) implements PoolBatchRule {
    @Override
    public List<String> check(PoolBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
