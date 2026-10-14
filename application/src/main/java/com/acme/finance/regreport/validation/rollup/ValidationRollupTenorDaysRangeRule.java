package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record ValidationRollupTenorDaysRangeRule(int min, int max) implements ValidationRollupRule {
    @Override
    public List<String> check(ValidationRollup item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
