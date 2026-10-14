package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineAssignmentBatchSizeRangeRule(
        int min,
        int max) implements DefaultCreditLineAssignmentRule {
    @Override
    public List<String> check(DefaultCreditLineAssignment item) {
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
