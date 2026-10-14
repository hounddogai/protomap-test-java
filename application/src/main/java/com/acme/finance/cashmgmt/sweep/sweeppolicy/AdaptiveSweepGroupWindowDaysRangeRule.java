package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepGroupWindowDaysRangeRule(int min, int max) implements AdaptiveSweepGroupRule {
    @Override
    public List<String> check(AdaptiveSweepGroup item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
