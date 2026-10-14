package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRuleApprovedGuardRule(int limit) implements ScheduleRuleRule {
    @Override
    public List<String> check(ScheduleRule item) {
        if (item.isApproved() && item.getStartsAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("starts at %s exceeds %s while approved", item.getStartsAt(), limit)));
        }
        return new ArrayList<>();
    }
}
