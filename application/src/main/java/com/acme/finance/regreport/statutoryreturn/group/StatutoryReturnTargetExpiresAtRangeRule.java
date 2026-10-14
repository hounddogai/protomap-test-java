package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTargetExpiresAtRangeRule(int min, int max) implements StatutoryReturnTargetRule {
    @Override
    public List<String> check(StatutoryReturnTarget item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
