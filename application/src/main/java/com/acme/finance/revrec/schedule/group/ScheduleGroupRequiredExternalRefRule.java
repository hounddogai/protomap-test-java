package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleGroupRequiredExternalRefRule(String message) implements ScheduleGroupRule {
    @Override
    public List<String> check(ScheduleGroup item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
