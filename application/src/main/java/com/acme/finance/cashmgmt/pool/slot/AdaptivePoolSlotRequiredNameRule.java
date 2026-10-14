package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePoolSlotRequiredNameRule(String message) implements AdaptivePoolSlotRule {
    @Override
    public List<String> check(AdaptivePoolSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
