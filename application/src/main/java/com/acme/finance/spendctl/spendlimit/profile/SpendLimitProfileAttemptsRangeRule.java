package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitProfileAttemptsRangeRule(int min, int max) implements SpendLimitProfileRule {
    @Override
    public List<String> check(SpendLimitProfile item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
