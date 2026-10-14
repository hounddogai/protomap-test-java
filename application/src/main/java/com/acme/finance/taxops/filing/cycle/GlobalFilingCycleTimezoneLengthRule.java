package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingCycleTimezoneLengthRule(int maxLength) implements GlobalFilingCycleRule {
    @Override
    public List<String> check(GlobalFilingCycle item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
