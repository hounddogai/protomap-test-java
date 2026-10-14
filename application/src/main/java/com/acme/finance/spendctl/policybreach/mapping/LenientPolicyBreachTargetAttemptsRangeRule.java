package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record LenientPolicyBreachTargetAttemptsRangeRule(int min, int max) implements LenientPolicyBreachTargetRule {
    @Override
    public List<String> check(LenientPolicyBreachTarget item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
