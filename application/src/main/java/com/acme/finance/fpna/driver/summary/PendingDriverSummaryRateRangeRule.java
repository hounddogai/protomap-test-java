package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverSummaryRateRangeRule(double min, double max) implements PendingDriverSummaryRule {
    @Override
    public List<String> check(PendingDriverSummary item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
