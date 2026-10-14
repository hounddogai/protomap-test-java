package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateAssignmentWeightRangeRule(double min, double max) implements TemplateAssignmentRule {
    @Override
    public List<String> check(TemplateAssignment item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
