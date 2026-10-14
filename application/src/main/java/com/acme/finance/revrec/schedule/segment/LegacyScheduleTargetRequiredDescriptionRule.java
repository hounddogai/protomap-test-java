package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleTargetRequiredDescriptionRule(String message) implements LegacyScheduleTargetRule {
    @Override
    public List<String> check(LegacyScheduleTarget item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
