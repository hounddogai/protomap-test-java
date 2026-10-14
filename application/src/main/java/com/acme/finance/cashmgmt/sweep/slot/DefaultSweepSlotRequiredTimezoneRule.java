package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record DefaultSweepSlotRequiredTimezoneRule(String message) implements DefaultSweepSlotRule {
    @Override
    public List<String> check(DefaultSweepSlot item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
