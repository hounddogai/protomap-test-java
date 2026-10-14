package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalScheduleNoticeTitleLengthRule(int maxLength) implements GlobalScheduleNoticeRule {
    @Override
    public List<String> check(GlobalScheduleNotice item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
