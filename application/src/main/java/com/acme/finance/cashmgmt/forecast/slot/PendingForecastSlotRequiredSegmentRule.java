package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingForecastSlotRequiredSegmentRule(String message) implements PendingForecastSlotRule {
    @Override
    public List<String> check(PendingForecastSlot item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
