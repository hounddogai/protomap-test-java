package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleNoticeLabelLengthRule(int maxLength) implements SeasonalScheduleNoticeRule {
    @Override
    public List<String> check(SeasonalScheduleNotice item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
