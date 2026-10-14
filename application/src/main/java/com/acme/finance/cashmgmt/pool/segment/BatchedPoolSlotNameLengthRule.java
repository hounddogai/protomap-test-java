package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolSlotNameLengthRule(int maxLength) implements BatchedPoolSlotRule {
    @Override
    public List<String> check(BatchedPoolSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
