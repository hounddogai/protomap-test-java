package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public record AccrualScoreScoreRangeRule(double min, double max) implements AccrualScoreRule {
    @Override
    public List<String> check(AccrualScore item) {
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
