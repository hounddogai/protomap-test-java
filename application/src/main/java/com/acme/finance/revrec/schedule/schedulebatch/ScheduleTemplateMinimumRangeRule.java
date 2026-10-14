package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleTemplateMinimumRangeRule(double min, double max) implements ScheduleTemplateRule {
    @Override
    public List<String> check(ScheduleTemplate item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
