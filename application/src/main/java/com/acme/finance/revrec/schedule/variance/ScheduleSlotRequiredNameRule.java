package com.acme.finance.revrec.schedule.variance;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSlotRequiredNameRule(String message) implements ScheduleSlotRule {
    @Override
    public List<String> check(ScheduleSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
