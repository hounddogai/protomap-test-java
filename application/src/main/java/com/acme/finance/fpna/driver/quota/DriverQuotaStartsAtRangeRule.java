package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public record DriverQuotaStartsAtRangeRule(int min, int max) implements DriverQuotaRule {
    @Override
    public List<String> check(DriverQuota item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
