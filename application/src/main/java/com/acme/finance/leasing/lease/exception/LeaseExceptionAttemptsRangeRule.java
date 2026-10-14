package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record LeaseExceptionAttemptsRangeRule(int min, int max) implements LeaseExceptionRule {
    @Override
    public List<String> check(LeaseException item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
