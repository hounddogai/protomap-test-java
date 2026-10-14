package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalScheduleNoticeStartsAtRangeRule(int min, int max) implements GlobalScheduleNoticeRule {
    @Override
    public List<String> check(GlobalScheduleNotice item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
