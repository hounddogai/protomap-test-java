package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public record ScheduleBundleSourceLengthRule(int maxLength) implements ScheduleBundleRule {
    @Override
    public List<String> check(ScheduleBundle item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
