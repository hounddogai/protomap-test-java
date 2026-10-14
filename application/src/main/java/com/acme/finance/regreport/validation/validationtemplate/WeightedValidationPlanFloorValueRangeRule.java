package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationPlanFloorValueRangeRule(double min, double max) implements WeightedValidationPlanRule {
    @Override
    public List<String> check(WeightedValidationPlan item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
