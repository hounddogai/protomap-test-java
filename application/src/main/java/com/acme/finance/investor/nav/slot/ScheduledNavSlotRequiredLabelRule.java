package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavSlotRequiredLabelRule(String message) implements ScheduledNavSlotRule {
    @Override
    public List<String> check(ScheduledNavSlot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
