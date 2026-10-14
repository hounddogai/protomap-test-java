package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentScoreRangeRule(
        double min,
        double max) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
