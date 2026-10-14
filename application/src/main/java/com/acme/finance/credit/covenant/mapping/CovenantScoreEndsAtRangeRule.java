package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record CovenantScoreEndsAtRangeRule(int min, int max) implements CovenantScoreRule {
    @Override
    public List<String> check(CovenantScore item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
