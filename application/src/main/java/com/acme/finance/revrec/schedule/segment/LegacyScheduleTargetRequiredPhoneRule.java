package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleTargetRequiredPhoneRule(String message) implements LegacyScheduleTargetRule {
    @Override
    public List<String> check(LegacyScheduleTarget item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
