package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalScheduleNoticeCodePrefixRule(String prefix) implements SeasonalScheduleNoticeRule {
    @Override
    public List<String> check(SeasonalScheduleNotice item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
