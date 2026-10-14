package com.acme.finance.revrec.schedule.item;

import java.util.ArrayList;
import java.util.List;

public record ScheduleItemTenorDaysRangeRule(int min, int max) implements ScheduleItemRule {
    @Override
    public List<String> check(ScheduleItem item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
