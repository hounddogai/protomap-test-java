package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateCycleAmountRangeRule(double min, double max) implements BatchedTemplateCycleRule {
    @Override
    public List<String> check(BatchedTemplateCycle item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
