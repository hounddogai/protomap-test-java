package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleGroupRequiredCodeRule(String message) implements CappedScheduleGroupRule {
    @Override
    public List<String> check(CappedScheduleGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
