package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSummaryRequiredNameRule(String message) implements ScheduleSummaryRule {
    @Override
    public List<String> check(ScheduleSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
