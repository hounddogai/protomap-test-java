package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavGroupQuantityRangeRule(int min, int max) implements NavGroupRule {
    @Override
    public List<String> check(NavGroup item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
