package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavSlotRequiredCodeRule(String message) implements ScheduledNavSlotRule {
    @Override
    public List<String> check(ScheduledNavSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
