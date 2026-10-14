package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingRuleBookingDateRangeRule(int min, int max) implements ScheduledFilingRuleRule {
    @Override
    public List<String> check(ScheduledFilingRule item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
