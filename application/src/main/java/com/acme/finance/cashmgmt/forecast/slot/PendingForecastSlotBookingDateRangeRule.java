package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingForecastSlotBookingDateRangeRule(int min, int max) implements PendingForecastSlotRule {
    @Override
    public List<String> check(PendingForecastSlot item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
