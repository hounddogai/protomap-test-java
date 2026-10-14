package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalScheduleNoticeRequiredLabelRule(String message) implements GlobalScheduleNoticeRule {
    @Override
    public List<String> check(GlobalScheduleNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
