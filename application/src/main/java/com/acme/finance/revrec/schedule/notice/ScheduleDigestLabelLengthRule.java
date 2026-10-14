package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleDigestLabelLengthRule(int maxLength) implements ScheduleDigestRule {
    @Override
    public List<String> check(ScheduleDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
