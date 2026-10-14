package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public record SchedulePlanRequiredNameRule(String message) implements SchedulePlanRule {
    @Override
    public List<String> check(SchedulePlan item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
