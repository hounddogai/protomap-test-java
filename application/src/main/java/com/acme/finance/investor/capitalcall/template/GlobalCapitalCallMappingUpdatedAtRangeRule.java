package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallMappingUpdatedAtRangeRule(int min, int max) implements GlobalCapitalCallMappingRule {
    @Override
    public List<String> check(GlobalCapitalCallMapping item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
