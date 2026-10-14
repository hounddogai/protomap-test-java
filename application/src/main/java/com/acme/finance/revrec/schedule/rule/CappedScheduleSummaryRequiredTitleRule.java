package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedScheduleSummaryRequiredTitleRule(String message) implements CappedScheduleSummaryRule {
    @Override
    public List<String> check(CappedScheduleSummary item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
