package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationMappingBatchSizeRangeRule(int min, int max) implements LegacyAllocationMappingRule {
    @Override
    public List<String> check(LegacyAllocationMapping item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
