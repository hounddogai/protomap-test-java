package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineBatchScoreRangeRule(double min, double max) implements RollingCreditLineBatchRule {
    @Override
    public List<String> check(RollingCreditLineBatch item) {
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
