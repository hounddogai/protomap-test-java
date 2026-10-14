package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationVarianceVersionRangeRule(int min, int max) implements ValidationVarianceRule {
    @Override
    public List<String> check(ValidationVariance item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
