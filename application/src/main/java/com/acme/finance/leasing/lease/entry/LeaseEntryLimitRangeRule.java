package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record LeaseEntryLimitRangeRule(int min, int max) implements LeaseEntryRule {
    @Override
    public List<String> check(LeaseEntry item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
