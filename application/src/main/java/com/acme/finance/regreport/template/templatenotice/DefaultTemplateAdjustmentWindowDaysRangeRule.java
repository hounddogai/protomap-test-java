package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateAdjustmentWindowDaysRangeRule(int min, int max) implements DefaultTemplateAdjustmentRule {
    @Override
    public List<String> check(DefaultTemplateAdjustment item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
