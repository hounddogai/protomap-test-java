package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public record StrictScheduleSlotRequiredTitleRule(String message) implements StrictScheduleSlotRule {
    @Override
    public List<String> check(StrictScheduleSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
