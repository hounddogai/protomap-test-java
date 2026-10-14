package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleVarianceRequiredNotesRule(String message) implements AdaptiveScheduleVarianceRule {
    @Override
    public List<String> check(AdaptiveScheduleVariance item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
