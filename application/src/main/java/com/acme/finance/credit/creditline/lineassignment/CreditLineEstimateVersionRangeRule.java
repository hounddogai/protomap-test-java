package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record CreditLineEstimateVersionRangeRule(int min, int max) implements CreditLineEstimateRule {
    @Override
    public List<String> check(CreditLineEstimate item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
