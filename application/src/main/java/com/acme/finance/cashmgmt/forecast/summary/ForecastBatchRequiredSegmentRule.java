package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastBatchRequiredSegmentRule(String message) implements ForecastBatchRule {
    @Override
    public List<String> check(ForecastBatch item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
