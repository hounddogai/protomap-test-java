package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSlotRequiredCodeRule(String message) implements GlobalSweepSlotRule {
    @Override
    public List<String> check(GlobalSweepSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
