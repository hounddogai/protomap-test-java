package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalScheduleNoticeRequiredTitleRule(String message) implements GlobalScheduleNoticeRule {
    @Override
    public List<String> check(GlobalScheduleNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
