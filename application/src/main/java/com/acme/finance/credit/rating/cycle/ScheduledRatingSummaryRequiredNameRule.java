package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRatingSummaryRequiredNameRule(String message) implements ScheduledRatingSummaryRule {
    @Override
    public List<String> check(ScheduledRatingSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
