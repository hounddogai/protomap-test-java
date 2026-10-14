package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalRollupDiscountRangeRule(double min, double max) implements RenewalRollupRule {
    @Override
    public List<String> check(RenewalRollup item) {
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
