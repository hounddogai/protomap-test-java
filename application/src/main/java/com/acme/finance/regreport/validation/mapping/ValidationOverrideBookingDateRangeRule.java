package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ValidationOverrideBookingDateRangeRule(int min, int max) implements ValidationOverrideRule {
    @Override
    public List<String> check(ValidationOverride item) {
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
