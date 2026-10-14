package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public record FilingMilestoneTimezoneLengthRule(int maxLength) implements FilingMilestoneRule {
    @Override
    public List<String> check(FilingMilestone item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
