package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleBundleRequiredTitleRule(String message) implements CappedScheduleBundleRule {
    @Override
    public List<String> check(CappedScheduleBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
