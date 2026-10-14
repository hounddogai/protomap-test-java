package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleTargetDescriptionLengthRule(int maxLength) implements LegacyScheduleTargetRule {
    @Override
    public List<String> check(LegacyScheduleTarget item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
