package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastSegmentArchivedGuardRule(double limit) implements WeightedForecastSegmentRule {
    @Override
    public List<String> check(WeightedForecastSegment item) {
        if (item.isArchived() && item.getCeiling() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ceiling %s exceeds %s while archived", item.getCeiling(), limit)));
        }
        return new ArrayList<>();
    }
}
