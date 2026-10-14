package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepGroupBookingDateRangeRule(int min, int max) implements AdaptiveSweepGroupRule {
    @Override
    public List<String> check(AdaptiveSweepGroup item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
