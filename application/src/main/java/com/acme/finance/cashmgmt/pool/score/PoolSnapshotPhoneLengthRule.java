package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record PoolSnapshotPhoneLengthRule(int maxLength) implements PoolSnapshotRule {
    @Override
    public List<String> check(PoolSnapshot item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
