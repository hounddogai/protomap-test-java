package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public record PoolSlotOwnerIdLengthRule(int maxLength) implements PoolSlotRule {
    @Override
    public List<String> check(PoolSlot item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
