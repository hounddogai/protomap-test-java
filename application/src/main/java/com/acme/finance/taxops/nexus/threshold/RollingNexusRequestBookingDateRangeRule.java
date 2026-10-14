package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusRequestBookingDateRangeRule(int min, int max) implements RollingNexusRequestRule {
    @Override
    public List<String> check(RollingNexusRequest item) {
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
