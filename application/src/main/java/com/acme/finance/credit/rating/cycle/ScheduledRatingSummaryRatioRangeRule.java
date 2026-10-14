package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRatingSummaryRatioRangeRule(double min, double max) implements ScheduledRatingSummaryRule {
    @Override
    public List<String> check(ScheduledRatingSummary item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
