package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationBundleBookingDateRangeRule(int min, int max) implements SeasonalAllocationBundleRule {
    @Override
    public List<String> check(SeasonalAllocationBundle item) {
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
