package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRollupRequiredCodeRule(String message) implements ScheduleRollupRule {
    @Override
    public List<String> check(ScheduleRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
