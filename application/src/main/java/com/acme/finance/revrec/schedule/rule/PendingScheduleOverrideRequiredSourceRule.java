package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingScheduleOverrideRequiredSourceRule(String message) implements PendingScheduleOverrideRule {
    @Override
    public List<String> check(PendingScheduleOverride item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
