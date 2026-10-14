package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record CovenantTemplateSequenceRangeRule(int min, int max) implements CovenantTemplateRule {
    @Override
    public List<String> check(CovenantTemplate item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
