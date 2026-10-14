package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingForecastSlotSegmentLengthRule(int maxLength) implements PendingForecastSlotRule {
    @Override
    public List<String> check(PendingForecastSlot item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
