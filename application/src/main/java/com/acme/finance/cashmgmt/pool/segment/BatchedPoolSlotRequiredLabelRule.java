package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedPoolSlotRequiredLabelRule(String message) implements BatchedPoolSlotRule {
    @Override
    public List<String> check(BatchedPoolSlot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
