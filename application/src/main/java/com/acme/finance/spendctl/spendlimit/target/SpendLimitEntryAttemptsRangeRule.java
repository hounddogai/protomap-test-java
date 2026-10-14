package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitEntryAttemptsRangeRule(int min, int max) implements SpendLimitEntryRule {
    @Override
    public List<String> check(SpendLimitEntry item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
