package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseBatchRequiredSegmentRule(String message) implements SeasonalPeriodCloseBatchRule {
    @Override
    public List<String> check(SeasonalPeriodCloseBatch item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
