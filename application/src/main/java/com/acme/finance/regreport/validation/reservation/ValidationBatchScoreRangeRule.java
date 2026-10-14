package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ValidationBatchScoreRangeRule(double min, double max) implements ValidationBatchRule {
    @Override
    public List<String> check(ValidationBatch item) {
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
