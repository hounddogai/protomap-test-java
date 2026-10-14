package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SchedulePolicyRequiredCodeRule(String message) implements SchedulePolicyRule {
    @Override
    public List<String> check(SchedulePolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
