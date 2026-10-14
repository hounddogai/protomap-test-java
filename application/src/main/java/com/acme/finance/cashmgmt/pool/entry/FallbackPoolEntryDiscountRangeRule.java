package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolEntryDiscountRangeRule(double min, double max) implements FallbackPoolEntryRule {
    @Override
    public List<String> check(FallbackPoolEntry item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
