package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduleClaimRequiredCodeRule(String message) implements ScheduleClaimRule {
    @Override
    public List<String> check(ScheduleClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
