package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record RollingEliminationDigestStartsAtRangeRule(int min, int max) implements RollingEliminationDigestRule {
    @Override
    public List<String> check(RollingEliminationDigest item) {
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
