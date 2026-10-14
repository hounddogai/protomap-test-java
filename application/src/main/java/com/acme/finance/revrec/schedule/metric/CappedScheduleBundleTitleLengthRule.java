package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleBundleTitleLengthRule(int maxLength) implements CappedScheduleBundleRule {
    @Override
    public List<String> check(CappedScheduleBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
