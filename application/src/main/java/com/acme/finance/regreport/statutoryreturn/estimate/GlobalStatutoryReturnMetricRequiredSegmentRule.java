package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalStatutoryReturnMetricRequiredSegmentRule(
        String message) implements GlobalStatutoryReturnMetricRule {
    @Override
    public List<String> check(GlobalStatutoryReturnMetric item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
