package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleNoticeRequiredLabelRule(String message) implements SeasonalScheduleNoticeRule {
    @Override
    public List<String> check(SeasonalScheduleNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
