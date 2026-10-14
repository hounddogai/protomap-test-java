package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public record ScheduleDigestRevisionRangeRule(int min, int max) implements ScheduleDigestRule {
    @Override
    public List<String> check(ScheduleDigest item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
