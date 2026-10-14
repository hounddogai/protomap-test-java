package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationTierStartsAtRangeRule(int min, int max) implements ValidationTierRule {
    @Override
    public List<String> check(ValidationTier item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
