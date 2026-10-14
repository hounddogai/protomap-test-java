package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationNoticeDurationMinutesRangeRule(int min, int max) implements StrictAllocationNoticeRule {
    @Override
    public List<String> check(StrictAllocationNotice item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
