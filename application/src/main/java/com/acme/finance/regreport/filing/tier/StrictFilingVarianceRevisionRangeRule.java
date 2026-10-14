package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingVarianceRevisionRangeRule(int min, int max) implements StrictFilingVarianceRule {
    @Override
    public List<String> check(StrictFilingVariance item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
