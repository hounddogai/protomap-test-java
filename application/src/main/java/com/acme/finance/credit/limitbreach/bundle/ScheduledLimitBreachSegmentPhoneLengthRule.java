package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledLimitBreachSegmentPhoneLengthRule(int maxLength) implements ScheduledLimitBreachSegmentRule {
    @Override
    public List<String> check(ScheduledLimitBreachSegment item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
