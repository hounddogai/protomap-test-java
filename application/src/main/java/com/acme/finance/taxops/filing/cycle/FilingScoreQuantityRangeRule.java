package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingScoreQuantityRangeRule(int min, int max) implements FilingScoreRule {
    @Override
    public List<String> check(FilingScore item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
