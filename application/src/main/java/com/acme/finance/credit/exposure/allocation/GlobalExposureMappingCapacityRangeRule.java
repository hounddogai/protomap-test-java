package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record GlobalExposureMappingCapacityRangeRule(int min, int max) implements GlobalExposureMappingRule {
    @Override
    public List<String> check(GlobalExposureMapping item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
