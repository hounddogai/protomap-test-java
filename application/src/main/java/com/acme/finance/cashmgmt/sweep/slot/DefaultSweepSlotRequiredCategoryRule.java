package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record DefaultSweepSlotRequiredCategoryRule(String message) implements DefaultSweepSlotRule {
    @Override
    public List<String> check(DefaultSweepSlot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
