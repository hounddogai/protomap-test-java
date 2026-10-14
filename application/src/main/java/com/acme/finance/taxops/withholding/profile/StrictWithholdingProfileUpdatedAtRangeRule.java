package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictWithholdingProfileUpdatedAtRangeRule(int min, int max) implements StrictWithholdingProfileRule {
    @Override
    public List<String> check(StrictWithholdingProfile item) {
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
