package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupUpdatedAtRangeRule(int min, int max) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
